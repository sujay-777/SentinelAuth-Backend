package com.sujay.SentinelAuth_Backend.dto.request;

import lombok.Data;

@Data
public class UpdateProfileRequest {

    private String avatarUrl;
    private String fullName;

}
