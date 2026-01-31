package com.sujay.SentinelAuth_Backend.dto.response;


import lombok.Builder;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
public class UserProfileResponse {

    private UUID id;
    private String email;
    private String fullName;
    private String avatarUrl;
    private String role;

    private boolean mfaEnabled;
    private boolean active;
    private boolean locked;

    private Instant lastLogin; // this is for the global pointing
    private int riskScore;

}
