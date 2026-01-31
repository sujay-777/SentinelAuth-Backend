package com.sujay.SentinelAuth_Backend.repository;

import com.sujay.SentinelAuth_Backend.entity.User;
import org.springframework.boot.autoconfigure.flyway.FlywayProperties;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
}
