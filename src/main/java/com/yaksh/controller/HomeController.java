//package com.yaksh.controller;
//
//import com.yaksh.response.ApiResponse;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RestController
//public class HomeController {
//
//    @GetMapping
//    public ApiResponse HomeControllerHandler(){
//        ApiResponse apiResponse = new ApiResponse();
//        apiResponse.setMessage("Welcome to e-commerce multi vendor system");
//        return apiResponse;
//    }
//}


package com.yaksh.controller;

import com.yaksh.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/") // Explicitly "/" define kar diya hai safety ke liye
    public ApiResponse HomeControllerHandler(){
        ApiResponse apiResponse = new ApiResponse();
        apiResponse.setMessage("Welcome to e-commerce multi vendor system");
        return apiResponse;
    }
}