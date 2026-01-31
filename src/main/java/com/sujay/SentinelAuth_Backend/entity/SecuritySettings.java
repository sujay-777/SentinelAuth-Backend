package com.sujay.SentinelAuth_Backend.entity;

import com.sujay.SentinelAuth_Backend.entity.User;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "security_settings",
        indexes = {
                @Index(name = "idx_security_user_id", columnList = "user_id")
        }
)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SecuritySettings {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "require_mfa", nullable = false)
    private boolean requireMfa = false;

    @Column(name = "alert_on_new_device", nullable = false)
    private boolean alertOnNewDevice = true;

    @Column(name = "alert_on_suspicious_login", nullable = false)
    private boolean alertOnSuspiciousLogin = true;

    @Column(name = "max_failed_attempts", nullable = false)
    private int maxFailedAttempts = 5;

    @Column(name = "lock_duration_minutes", nullable = false)
    private int lockDurationMinutes = 30;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;


}
