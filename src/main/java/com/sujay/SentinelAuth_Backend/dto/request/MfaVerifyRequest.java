package com.sujay.SentinelAuth_Backend.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MfaVerifyRequest {

    @NotBlank
    private String email;

    @NotBlank
    private String otp;


}
