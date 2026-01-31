package com.sujay.SentinelAuth_Backend.repository;

import com.sujay.SentinelAuth_Backend.entity.AuditLog;
import com.sujay.SentinelAuth_Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AuditLogRepository extends JpaRepository<AuditLog, String> {
    List<AuditLog> findByUser(User user);

    List<AuditLog> findByUserOrderByTimestampDesc(User user);

    List<AuditLog> findByTimestampAfterOrderByTimestampDesc(java.time.LocalDateTime after);
}
