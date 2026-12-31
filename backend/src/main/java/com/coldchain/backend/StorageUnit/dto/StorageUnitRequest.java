
package com.coldchain.backend.StorageUnit.dto;

import com.coldchain.backend.StorageUnit.enums.StorageUnitType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record StorageUnitRequest(

        @NotNull(message = "Facility ID is required")
        Long facilityId,

        @NotBlank(message = "Storage unit name is required")
        @Size(max = 150, message = "Name cannot exceed 150 characters")
        String name,

        @NotNull(message = "Storage unit type is required")
        StorageUnitType unitType

) {
}
