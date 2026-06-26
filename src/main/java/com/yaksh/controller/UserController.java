//package com.yaksh.controller;
//
//
//import com.yaksh.Service.UserService;
//import com.yaksh.domain.USER_ROLE;
//import com.yaksh.model.User;
//import com.yaksh.response.AuthResponse;
//import com.yaksh.response.SignupRequest;
//import lombok.Getter;
//import lombok.RequiredArgsConstructor;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequiredArgsConstructor
//public class UserController {
//
//    private final UserService userService;
//
//    @GetMapping("/Users/profile")
//    public ResponseEntity<User> createUserHandler(
//            @RequestHeader("authorization") String jwt) throws Exception {
//        User user = userService.findUserByJwtToken(jwt);
//
//        return ResponseEntity.ok(user);
//    }
//}


package com.yaksh.controller;

import com.yaksh.Service.UserService;
import com.yaksh.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users") // Add this: Taki security filter ispe apply ho
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    // Final URL: GET http://localhost:5454/api/users/profile
    @GetMapping("/profile")
    public ResponseEntity<User> getUserProfileHandler(
            @RequestHeader("Authorization") String jwt) throws Exception {

        // userService ka use karke user find karein
        User user = userService.findUserByJwtToken(jwt);

        return ResponseEntity.ok(user);
    }
}