package com.yaksh.response;

import lombok.Data;

@Data
public class ApiResponse {
    private String message;

    public ApiResponse(String s) {
    }

    public ApiResponse() {

    }
}
