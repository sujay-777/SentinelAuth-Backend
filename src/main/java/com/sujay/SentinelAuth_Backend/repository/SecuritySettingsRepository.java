package com.sujay.SentinelAuth_Backend.repository;

import com.sujay.SentinelAuth_Backend.entity.SecuritySettings;
import com.sujay.SentinelAuth_Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SecuritySettingsRepository extends JpaRepository<SecuritySettings, String> {
    Optional<SecuritySettings> findByUser(User user);
}
