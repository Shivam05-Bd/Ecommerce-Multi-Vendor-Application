package com.yaksh.controller;

import com.yaksh.Exception.SellerException;
import com.yaksh.Request.LoginOtpRequest;
import com.yaksh.Request.LoginRequest;
import com.yaksh.Service.Authservice;
import com.yaksh.Service.EmailService;
import com.yaksh.Service.SellerReportService;
import com.yaksh.Service.SellerService;
import com.yaksh.Util.OtpUtil;
import com.yaksh.domain.AccountStatus;
import com.yaksh.model.Seller;
import com.yaksh.model.SellerReport;
import com.yaksh.model.VerificationCode;
import com.yaksh.repository.VerificationCodeRepository;
import com.yaksh.response.ApiResponse;
import com.yaksh.response.AuthResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/sellers")
public class SellerController {

    private final SellerService sellerService;
    private final VerificationCodeRepository verificationCodeRepository;
    private final Authservice authservice;
    private final EmailService emailService;
    private final SellerReportService sellerReportService;

    @PostMapping("/sent-otp")
    public ResponseEntity<ApiResponse> sentOtpHandler(@RequestBody LoginOtpRequest req, @RequestParam(required = false) String frontend_url) throws Exception {
        authservice.sentLoginOtp(req.getEmail(), req.getRole(), frontend_url);
        ApiResponse res = new ApiResponse();
        res.setMessage("OTP sent successfully to " + req.getEmail());
        return ResponseEntity.ok(res);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginSeller(@RequestBody LoginRequest req) throws Exception {
        AuthResponse authResponse = authservice.signing(req);
        return ResponseEntity.ok(authResponse);
    }

    @PatchMapping("/verify/{otp}")
    public ResponseEntity<Seller> verifyOtpHandler(@PathVariable String otp) throws Exception {
        VerificationCode verificationCode = verificationCodeRepository.findByOtp(otp);
        if (verificationCode == null) {
            throw new Exception("wrong otp...");
        }
        Seller seller = sellerService.verifyEmail(verificationCode.getEmail(), otp);
        return new ResponseEntity<>(seller, HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<Seller> createSeller(@RequestBody Seller seller) throws Exception {
        Seller savedSeller = sellerService.createSeller(seller);
        String otp = OtpUtil.generateOtp();

        VerificationCode verificationCode = new VerificationCode();
        verificationCode.setOtp(otp);
        verificationCode.setEmail(seller.getEmail());
        verificationCodeRepository.save(verificationCode);

        String subject = "Yaksh Bazaar email verification code";
        String text = "Welcome! Your OTP is " + otp;
        emailService.sendVerificationOtpEmail(seller.getEmail(), otp, subject, text, "http://localhost:3000/verify-seller/");

        return new ResponseEntity<>(savedSeller, HttpStatus.CREATED);
    }

    // --- UNIQUE MAPPINGS START HERE ---

    @GetMapping("/profile") // Ye profile ke liye hai
    public ResponseEntity<Seller> getSellerByJwt(@RequestHeader("Authorization") String jwt) throws Exception {
        Seller seller = sellerService.getSellerProfile(jwt);
        return new ResponseEntity<>(seller, HttpStatus.OK);
    }

    @GetMapping("/report") // FIXED: Pehle ye bhi "/profile" tha, ab "/report" kar diya
    public ResponseEntity<SellerReport> getSellerReport(@RequestHeader("Authorization") String jwt) throws Exception {
        Seller seller = sellerService.getSellerProfile(jwt);
        SellerReport report = sellerReportService.getSellerReport(seller);
        return new ResponseEntity<>(report, HttpStatus.OK);
    }

    // --- UNIQUE MAPPINGS END HERE ---

    @GetMapping("/{id}")
    public ResponseEntity<Seller> getSellerById(@PathVariable Long id) throws SellerException {
        Seller seller = sellerService.getSellerById(id);
        return new ResponseEntity<>(seller, HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<List<Seller>> getAllSellers(@RequestParam(required = false) AccountStatus status) {
        List<Seller> sellers = sellerService.getAllSellers(status);
        return ResponseEntity.ok(sellers);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Seller> updateSeller(@PathVariable Long id, @RequestBody Seller seller) throws Exception {
        Seller updatedSeller = sellerService.updateSeller(id, seller);
        return new ResponseEntity<>(updatedSeller, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSeller(@PathVariable Long id) throws Exception {
        sellerService.deleteSeller(id);
        return ResponseEntity.noContent().build();
    }
}