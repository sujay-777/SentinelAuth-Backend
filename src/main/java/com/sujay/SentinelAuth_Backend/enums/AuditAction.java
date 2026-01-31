package com.sujay.SentinelAuth_Backend.enums;

public enum AuditAction {
    LOGIN,
    LOGOUT,
    PASSWORD_CHANGE,
    MFA_ENABLED,
    MFA_DISABLED,
    DEVICE_TRUSTED,
    DEVICE_UNTRUSTED,
    USER_LOCKED,
    USER_UNLOCKED,
    ROLE_CHANGED,
    PROFILE_UPDATED,
    FAILED_LOGIN,
    OTHER
}
