package com.sujay.SentinelAuth_Backend.repository;

import com.sujay.SentinelAuth_Backend.entity.IPBlacklist;
import com.sujay.SentinelAuth_Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface IPBlacklistRepository extends JpaRepository<IPBlacklist, String> {
    Optional<IPBlacklist> findByIpAddress(String ipAddress);

    List<IPBlacklist> findByAddedBy(User user);
}
