package com.sujay.SentinelAuth_Backend.enums;

public enum MFAType {
    TOTP,       // Time-based One-Time Password (Google Authenticator, Authy)
    SMS,        // SMS OTP
    EMAIL,      // Email OTP
    PUSH        // Push notification-based MFA
}
