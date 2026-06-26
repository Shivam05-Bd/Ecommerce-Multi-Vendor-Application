package com.yaksh.Service.impl;

import com.yaksh.AppConfig.JwtProvider;
import com.yaksh.Request.LoginRequest;
import com.yaksh.Service.Authservice;
import com.yaksh.Service.EmailService;
import com.yaksh.Util.OtpUtil;
import com.yaksh.domain.USER_ROLE;
import com.yaksh.model.Cart;
import com.yaksh.model.Seller;
import com.yaksh.model.User;
import com.yaksh.model.VerificationCode;
import com.yaksh.repository.CartRepository;
import com.yaksh.repository.SellerRepository;
import com.yaksh.repository.UserRepository;
import com.yaksh.repository.VerificationCodeRepository;
import com.yaksh.response.AuthResponse;
import com.yaksh.response.SignupRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements Authservice {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CartRepository cartRepository;
    private final JwtProvider jwtProvider;
    private final VerificationCodeRepository verificationCodeRepository;
    private final EmailService emailService;
    private final CustomUserServiceImpl customUserService;
    private final SellerRepository sellerRepository;

    @Override
    public void sentLoginOtp(String email, USER_ROLE role, String frontend_url) throws Exception {
        // Clean Email: Agar prefix ke saath aaya hai toh use hatao DB check ke liye
        String actualEmail = email;
        if (email.startsWith("seller_")) {
            actualEmail = email.substring(7);
        } else if (email.startsWith("signing_")) {
            actualEmail = email.substring(8);
        }

        // 1. Role wise check
        if (role.equals(USER_ROLE.ROLE_SELLER)) {
            Seller seller = sellerRepository.findByEmail(actualEmail);
            if (seller == null) throw new Exception("Seller not found with email: " + actualEmail);
        } else {
            User user = userRepository.findByEmail(actualEmail);
            if (user == null) throw new Exception("User not found with email: " + actualEmail);
        }

        // 2. Manage OTP
        VerificationCode isExist = verificationCodeRepository.findByEmail(actualEmail);
        if (isExist != null) {
            verificationCodeRepository.delete(isExist);
        }

        String otp = OtpUtil.generateOtp();
        VerificationCode verificationCode = new VerificationCode();
        verificationCode.setOtp(otp);
        verificationCode.setEmail(actualEmail);
        verificationCodeRepository.save(verificationCode);

        // 3. Send Email
        String subject = "Yaksh Bazar Login/Signup OTP";
        String text = "Your Login/Signup OTP is: " + otp;
        emailService.sendVerificationOtpEmail(actualEmail, otp, subject, text, frontend_url);
    }
//@Override
//public void sentLoginOtp(String email, USER_ROLE role, String frontend_url) throws Exception {
//    // 1. Clean and Trim Email
//    String actualEmail = email.trim(); // Space hatao
//    if (actualEmail.startsWith("seller_")) {
//        actualEmail = actualEmail.substring(7);
//    } else if (actualEmail.startsWith("signing_")) {
//        actualEmail = actualEmail.substring(8);
//    }
//
//    // 2. Role wise check (DB check)
//    if (role.equals(USER_ROLE.ROLE_SELLER)) {
//        Seller seller = sellerRepository.findByEmail(actualEmail);
//        if (seller == null) {
//            // Isse pata chalega ki DB mein user hai ya nahi
//            throw new Exception("Seller table mein ye email nahi mila: " + actualEmail);
//        }
//    } else {
//        User user = userRepository.findByEmail(actualEmail);
//        if (user == null) throw new Exception("User table mein ye email nahi mila: " + actualEmail);
//    }
//
//    // ... baaki OTP logic sahi hai ...
//
//    // 3. Send Email (Actual Email par hi bhejo)
//    emailService.sendVerificationOtpEmail(actualEmail, actualEmail, "Yaksh Bazar OTP", "OTP is: " + actualEmail, frontend_url);
//}

    @Override
    public String createUser(SignupRequest req) throws Exception {
        // OTP Validation
        VerificationCode verificationCode = verificationCodeRepository.findByEmail(req.getEmail());
        if (verificationCode == null || !verificationCode.getOtp().equals(req.getOtp())) {
            throw new Exception("Wrong OTP or OTP not found.");
        }

        User user = userRepository.findByEmail(req.getEmail());
        if (user == null) {
            User createdUser = new User();
            createdUser.setEmail(req.getEmail());
            createdUser.setFullName(req.getFullName());
            createdUser.setRole(USER_ROLE.ROLE_CUSTOMER);
            // Password ko OTP hi set kar rahe hain (as per your logic)
            createdUser.setPassword(passwordEncoder.encode(req.getOtp()));

            user = userRepository.save(createdUser);

            Cart cart = new Cart();
            cart.setUser(user);
            cartRepository.save(cart);
        }

        verificationCodeRepository.delete(verificationCode);

        Authentication authentication = authenticate(user.getEmail(), req.getOtp());
        return jwtProvider.generateToken(authentication);
    }

    @Override
    public AuthResponse signing(LoginRequest req) {
        // Yahan 'req.getEmail()' mein prefix hona zaroori hai (e.g. seller_abc@gmail.com)
        Authentication authentication = authenticate(req.getEmail(), req.getOtp());
        SecurityContextHolder.getContext().setAuthentication(authentication);

        String token = jwtProvider.generateToken(authentication);

        AuthResponse authResponse = new AuthResponse();
        authResponse.setJwt(token);
        authResponse.setMessage("Login success");

        String roleStr = authentication.getAuthorities().iterator().next().getAuthority();
        authResponse.setRole(USER_ROLE.valueOf(roleStr));

        return authResponse;

    }


    private Authentication authenticate(String username, String otp) {
        // 1. Prefix hatane ka sabse pakka tarika (Replace use karein)
        String actualEmail = username.replace("seller_", "").replace("signing_", "").trim();

        // Debugging ke liye console pe print karein
        System.out.println("DEBUG: Input Username = " + username);
        System.out.println("DEBUG: Cleaned Email = " + actualEmail);

        // 2. User details load karein
        UserDetails userDetails = customUserService.loadUserByUsername(actualEmail);

        if (userDetails == null) {
            throw new BadCredentialsException("Invalid username or password");
        }

        // 3. Database search (Hamesha Cleaned Email use karein)
        VerificationCode verificationCode = verificationCodeRepository.findByEmail(actualEmail);

        if (verificationCode == null) {
            // Agar yahan error aati hai, to check karein ki Cleaned Email sahi hai ya nahi
            throw new BadCredentialsException("OTP expired or not requested for: " + actualEmail);
        }

        // 4. OTP Check
        if (!verificationCode.getOtp().equals(otp.trim())) {
            throw new BadCredentialsException("Wrong OTP");
        }

        return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
    }
//    private Authentication authenticate(String username, String otp) {
//        // 1. Sabse pehle email ko clean karein (Prefix hatayein)
//        String actualEmail = username;
//
//        if (username.startsWith("seller_")) {
//            actualEmail = username.substring(7);
//        } else if (username.startsWith("signing_")) {
//            actualEmail = username.substring(8);
//        }
//
//        // Extra safety: spaces hatayein
//        actualEmail = actualEmail.trim();
//
//        // 2. Ab User details load karein (Hamesha actualEmail use karein)
//        UserDetails userDetails = customUserService.loadUserByUsername(actualEmail);
//
//        if (userDetails == null) {
//            throw new BadCredentialsException("Invalid username or password");
//        }
//
//        // 3. OTP Check (Yahan actualEmail pass karna zaroori hai!)
//        VerificationCode verificationCode = verificationCodeRepository.findByEmail(actualEmail);
//
//        if (verificationCode == null) {
//            // Ab yahan debug message mein sahi email dikhega
//            throw new BadCredentialsException("OTP expired or not requested for: " + actualEmail);
//        }
//
//        if (!verificationCode.getOtp().equals(otp.trim())) {
//            throw new BadCredentialsException("Wrong OTP");
//        }
//
//        return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//    }

//    private Authentication authenticate(String username, String otp) {
//        // 1. Normalize Email (Trim and LowerCase is important)
//        String actualEmail = username.trim().toLowerCase();
//
//        if (actualEmail.startsWith("seller_")) {
//            actualEmail = actualEmail.substring(7);
//        } else if (actualEmail.startsWith("signing_")) {
//            actualEmail = actualEmail.substring(8);
//        }
//
//        UserDetails userDetails = customUserService.loadUserByUsername(actualEmail);
//
//        if (userDetails == null) {
//            throw new BadCredentialsException("User not found");
//        }
//
//        // 2. OTP Check with Debugging
//        VerificationCode verificationCode = verificationCodeRepository.findByEmail(actualEmail);
//
//        // Yahan check karein ki DB mein kuch mila ya nahi
//        if (verificationCode == null) {
//            throw new BadCredentialsException("OTP expired or not requested for this email: " + actualEmail);
//        }
//
//        // String comparison check karein
//        if (!verificationCode.getOtp().equals(otp.trim())) {
//            throw new BadCredentialsException("Wrong OTP");
//        }
//
//        // 3. OTP Success - Optional: Delete after use
//        verificationCodeRepository.delete(verificationCode);
//
//        return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//    }
//    private Authentication authenticate(String username, String otp) {
//        String actualEmail = username;
//
//        // 1. Prefix hatana taaki DB ke email se match ho sake
//        if (username.startsWith("seller_")) {
//            actualEmail = username.substring(7);
//        } else if (username.startsWith("signing_")) {
//            actualEmail = username.substring(8);
//        }
//
//        // 2. IMPORTANT: loadUserByUsername ko actualEmail bhejo, prefix wala nahi!
//        UserDetails userDetails = customUserService.loadUserByUsername(actualEmail);
//
//        if (userDetails == null) {
//            throw new BadCredentialsException("Invalid username or password");
//        }
//
//        // 3. OTP Check
//        VerificationCode verificationCode = verificationCodeRepository.findByEmail(actualEmail);
//        if (verificationCode == null || !verificationCode.getOtp().equals(otp)) {
//            throw new BadCredentialsException("Wrong OTP");
//        }
//
//        return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//    }

//    private Authentication authenticate(String username, String otp) {
//        // 1. Get Actual Email for OTP Check (DB mein email bina prefix ke hota hai)
//        String actualEmail = username;
//        if (username.startsWith("seller_")) {
//            actualEmail = username.substring(7);
//        }
//
//        // 2. Load UserDetails via CustomUserService (Pass whole username with prefix)
//        UserDetails userDetails = customUserService.loadUserByUsername(username);
//
//        if (userDetails == null) {
//            throw new BadCredentialsException("Invalid username...");
//        }
//
//        // 3. OTP Validation from DB
//        VerificationCode verificationCode = verificationCodeRepository.findByEmail(actualEmail);
//
//        if (verificationCode == null || !verificationCode.getOtp().equals(otp)) {
//            throw new BadCredentialsException("Wrong OTP");
//        }
//
//        // Validation success: Delete OTP after use (Optional but secure)
//        // verificationCodeRepository.delete(verificationCode);
//
//        return new UsernamePasswordAuthenticationToken(userDetails, null, userDetails.getAuthorities());
//    }
}
