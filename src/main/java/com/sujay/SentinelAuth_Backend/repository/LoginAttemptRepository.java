package com.sujay.SentinelAuth_Backend.repository;

import com.sujay.SentinelAuth_Backend.entity.Device;
import com.sujay.SentinelAuth_Backend.entity.LoginAttempt;
import com.sujay.SentinelAuth_Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LoginAttemptRepository extends JpaRepository<LoginAttempt, String> {
    List<LoginAttempt> findByUser(User user);

    List<LoginAttempt> findByDevice(Device device);

    List<LoginAttempt> findByIsSuspiciousTrueOrderByTimestampDesc();

    List<LoginAttempt> findByUserAndTimestampAfter(User user, java.time.LocalDateTime after);
}
