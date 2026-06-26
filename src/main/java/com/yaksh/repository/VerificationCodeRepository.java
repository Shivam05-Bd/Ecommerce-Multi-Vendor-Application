//package com.yaksh.repository;
//
//import jakarta.persistence.Entity;
//import org.springframework.data.jpa.repository.JpaRepository;
//
//public interface VerificationCodeRepository extends JpaRepository<VerificationCodeRepository,Long> {
//
//    VerificationCodeRepository findByEmail(String email);
//
//    Object getOtp();
//}


package com.yaksh.repository;

import com.yaksh.model.VerificationCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VerificationCodeRepository extends JpaRepository<VerificationCode, Long> {

    // Iska return type 'VerificationCode' (Entity) hona chahiye na ki Repository
    VerificationCode findByEmail(String email);
    VerificationCode findByOtp(String otp);
}