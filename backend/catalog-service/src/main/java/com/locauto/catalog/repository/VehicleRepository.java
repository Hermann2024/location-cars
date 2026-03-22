package com.locauto.catalog.repository;

import com.locauto.catalog.entity.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VehicleRepository extends JpaRepository<VehicleEntity, Long> {
    Optional<VehicleEntity> findByCodeIgnoreCase(String code);
}
