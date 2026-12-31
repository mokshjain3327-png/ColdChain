
package com.coldchain.backend.StorageUnit.dto;

import com.coldchain.backend.StorageUnit.enums.StorageUnitType;

import java.time.Instant;

public record StorageUnitResponse(

        Long id,
        Long facilityId,
        String name,
        StorageUnitType unitType,
        Instant createdAt

) {
}
