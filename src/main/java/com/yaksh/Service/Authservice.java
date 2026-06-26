//package com.yaksh.Service;
//
//import com.yaksh.Request.LoginRequest;
//import com.yaksh.response.AuthResponse;
//import com.yaksh.response.SignupRequest;
//
//public interface Authservice {
//
//
//
//    void sentLoginOtp(String email) throws Exception;
//    String createUser(SignupRequest req) throws Exception;
//
//    AuthResponse signing(LoginRequest req);
//}

package com.yaksh.Service;

import com.yaksh.Request.LoginRequest;
import com.yaksh.domain.USER_ROLE;
import com.yaksh.response.AuthResponse;
import com.yaksh.response.SignupRequest;

public interface Authservice {
    void sentLoginOtp(String email, USER_ROLE role, String frontend_url) throws Exception;
    String createUser(SignupRequest req) throws Exception;
    AuthResponse signing(LoginRequest req) throws Exception; // Added throws Exception for consistency
}