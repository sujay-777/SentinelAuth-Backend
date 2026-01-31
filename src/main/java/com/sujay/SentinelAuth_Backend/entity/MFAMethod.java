package com.sujay.SentinelAuth_Backend.entity;


import com.sujay.SentinelAuth_Backend.enums.MFAType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "mfa_methods",
        indexes = {
                @Index(name = "idx_mfa_user_id", columnList = "user_id"),
                @Index(name = "idx_mfa_type", columnList = "type")
        }
)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MFAMethod {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private MFAType type;

    @Column(nullable = false)
    private String secret;

    @Column(name = "is_primary", nullable = false)
    private boolean isPrimary = false;

    @Column(name = "last_used")
    private LocalDateTime lastUsed;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false, nullable = false)
    private LocalDateTime createdAt;

}
