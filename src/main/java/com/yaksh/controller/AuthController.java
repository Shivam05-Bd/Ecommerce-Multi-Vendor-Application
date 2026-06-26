//package com.yaksh.controller;
//
//import com.yaksh.Request.LoginRequest;
//import com.yaksh.Service.Authservice;
//import com.yaksh.domain.USER_ROLE;
//import com.yaksh.response.ApiResponse;
//import com.yaksh.response.AuthResponse;
//import com.yaksh.response.SignupRequest;
//import com.yaksh.model.VerificationCode;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/auth")
//@RequiredArgsConstructor
//public class AuthController {
//
//    private final Authservice authservice;
//
//    // 1. SIGNUP: Naya user register karne ke liye
//    @PostMapping("/signup")
//    public ResponseEntity<AuthResponse> createUserHandler(@RequestBody SignupRequest req) throws Exception {
//        String jwt = authservice.createUser(req);
//
//        AuthResponse res = new AuthResponse();
//        res.setJwt(jwt);
//        res.setMessage("Register success");
//        res.setRole(USER_ROLE.ROLE_CUSTOMER);
//        return ResponseEntity.ok(res);
//    }
//
//    // 2. OTP SEND: Email par OTP bhejne ke liye
//    // RequestBody mein pura VerificationCode object ki jagah sirf email bhi le sakte hain
//    @PostMapping("/sent-otp")
//    public ResponseEntity<ApiResponse> sentOtpHandler(@RequestBody VerificationCode req) throws Exception {
//        authservice.sentLoginOtp(req.getEmail());
//        ApiResponse res = new ApiResponse();
//        res.setMessage("OTP sent successfully to " + req.getEmail());
//        return ResponseEntity.ok(res);
//    }
//
//    // 3. LOGIN: Registered user ko login karane ke liye
//    // Path ko "/signing" se badal kar "/login" ya "/signin" karein (Professional practice)
//    @PostMapping("/signin")
//    public ResponseEntity<AuthResponse> loginHandler(@RequestBody LoginRequest req) throws Exception {
//        AuthResponse authResponse = authservice.signing(req);
//        return ResponseEntity.ok(authResponse);
//    }
//}

package com.yaksh.controller;

import com.yaksh.Request.LoginOtpRequest;
import com.yaksh.Request.LoginRequest;
import com.yaksh.Service.Authservice;
import com.yaksh.domain.USER_ROLE;
import com.yaksh.response.ApiResponse;
import com.yaksh.response.AuthResponse;
import com.yaksh.response.SignupRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final Authservice authservice;

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> createUserHandler(@RequestBody SignupRequest req) throws Exception {
        // Create user logic
        String jwt = authservice.createUser(req);

        AuthResponse res = new AuthResponse();
        res.setJwt(jwt);
        res.setMessage("Register success");
        res.setRole(USER_ROLE.ROLE_CUSTOMER); // Enum direct use karein
        return ResponseEntity.ok(res);
    }


    @PostMapping("/sent-otp")
    public ResponseEntity<ApiResponse> sentOtpHandler(@RequestBody LoginOtpRequest req, @RequestParam(required = false) String frontend_url) throws Exception {

        // Safety Check: Agar role null hai to turant error do
        if (req.getRole() == null) {
            throw new Exception("Role is required in the request body (e.g., ROLE_CUSTOMER or ROLE_SELLER)");
        }

        authservice.sentLoginOtp(req.getEmail(), req.getRole(), frontend_url);

        ApiResponse res = new ApiResponse();
        res.setMessage("OTP sent successfully to " + req.getEmail());
        return ResponseEntity.ok(res);
    }

    @PostMapping("/signin")
    public ResponseEntity<AuthResponse> loginHandler(@RequestBody LoginRequest req) throws Exception {
        // AuthServiceImpl.signing method ko call karein
        AuthResponse authResponse = authservice.signing(req);
        return ResponseEntity.ok(authResponse);
    }
}