package com.sujay.SentinelAuth_Backend.entity;


import com.sujay.SentinelAuth_Backend.enums.RiskPatternType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
        name = "risk_patterns",
        indexes = {
                @Index(name = "idx_risk_user_id", columnList = "user_id"),
                @Index(name = "idx_risk_pattern_type", columnList = "pattern_type")
        }
)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RiskPattern {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(columnDefinition = "uuid")
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Enumerated(EnumType.STRING)
    @Column(name = "pattern_type", nullable = false, length = 50)
    private RiskPatternType patternType;

    @Column(name = "normal_value", length = 512)
    private String normalValue;

    @Column(name = "deviation_count", nullable = false)
    private int deviationCount = 0;

    @UpdateTimestamp
    @Column(name = "last_updated", nullable = false)
    private LocalDateTime lastUpdated;
}
