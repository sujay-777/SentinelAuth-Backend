package com.sujay.SentinelAuth_Backend.repository;

import com.sujay.SentinelAuth_Backend.entity.RiskPattern;
import com.sujay.SentinelAuth_Backend.enums.RiskPatternType;
import com.sujay.SentinelAuth_Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface RiskPatternRepository extends JpaRepository<RiskPattern, String> {
    List<RiskPattern> findByUser(User user);

    Optional<RiskPattern> findByUserAndPatternType(User user, RiskPatternType patternType);
}
