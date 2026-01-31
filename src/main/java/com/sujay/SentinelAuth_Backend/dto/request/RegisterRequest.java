package com.sujay.SentinelAuth_Backend.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "password is required")
    @Size(min = 8, message ="password must be atleast 8 characters")
    private String password;

    @NotBlank(message ="Full name is required")
    private String fullName;


    private String ip;
    private String userAgent;




}
