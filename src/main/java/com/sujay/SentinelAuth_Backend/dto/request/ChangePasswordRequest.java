package com.sujay.SentinelAuth_Backend.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ChangePasswordRequest {

    @NotBlank(message = "password(Old) can't be empty")
    private String OldPassword;

    @NotBlank(message = "password(new) can't be empty")
    @Size(min = 8)
    private String newPassword;


}
