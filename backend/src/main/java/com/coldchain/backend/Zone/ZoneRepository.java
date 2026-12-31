package com.coldchain.backend.Zone;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ZoneRepository extends JpaRepository<Zone, Long> {

    List<Zone> findAllByStorageUnit_Id(Long storageUnitId);
}