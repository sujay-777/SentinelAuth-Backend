package com.sujay.SentinelAuth_Backend.repository;

import com.sujay.SentinelAuth_Backend.entity.MFAMethod;
import com.sujay.SentinelAuth_Backend.enums.MFAType;
import com.sujay.SentinelAuth_Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MFAMethodRepository extends JpaRepository<MFAMethod, String> {

    List<MFAMethod> findByUser(User user);

    Optional<MFAMethod> findByUserAndType(User user, MFAType type);

    Optional<MFAMethod> findByUserAndIsPrimaryTrue(User user);

}
