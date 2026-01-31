package com.sujay.SentinelAuth_Backend.dto.response;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginStatusResponse {

    private String status;
    private String message;
    private boolean mfaRequired;

}
