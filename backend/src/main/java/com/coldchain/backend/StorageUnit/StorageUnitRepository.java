
package com.coldchain.backend.StorageUnit;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StorageUnitRepository
        extends JpaRepository<StorageUnit, Long> {

    List<StorageUnit> findAllByFacility_Id(Long facilityId);

}
