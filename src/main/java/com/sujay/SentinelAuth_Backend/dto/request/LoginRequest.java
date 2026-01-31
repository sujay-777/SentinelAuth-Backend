package com.sujay.SentinelAuth_Backend.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class LoginRequest {

    @Email(message = "Email format incorrect")
    @NotBlank(message = "Email can't be empty")
    private String email;

    @NotBlank(message = "Password cant be empty")
    @Size(min = 8, message = "Password must have min 8 character")
    private String password;

    private String ip;

    private String userAgent;





}
