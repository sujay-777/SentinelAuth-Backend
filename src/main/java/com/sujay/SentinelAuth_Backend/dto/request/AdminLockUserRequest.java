package com.sujay.SentinelAuth_Backend.dto.request;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class AdminLockUserRequest {

    @NotNull
    private UUID userId;

    @NotBlank
    private String reason;


}
