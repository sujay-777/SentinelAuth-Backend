package com.sujay.SentinelAuth_Backend.dto.response;


import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {

    private String status;
    private String token;

}
