package com.sujay.SentinelAuth_Backend.repository;


import com.sujay.SentinelAuth_Backend.entity.Device;
import com.sujay.SentinelAuth_Backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeviceRepository extends JpaRepository<Device, String> {

    Optional<Device> findByDeviceHash(String deviceHash);

    List<Device> findByUser(User user);

    List<Device> findByUserAndIsTrustedTrue(User user);
}
