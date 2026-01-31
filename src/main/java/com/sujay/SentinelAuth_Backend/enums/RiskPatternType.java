package com.sujay.SentinelAuth_Backend.enums;

public enum RiskPatternType {
    GEO_ANOMALY,        // Unusual country/city
    DEVICE_ANOMALY,     // New device not seen before
    LOGIN_TIME_ANOMALY, // Unusual login hour
    FAILED_ATTEMPTS,    // Multiple failed logins
    OTHER                // Any custom risk pattern

}
