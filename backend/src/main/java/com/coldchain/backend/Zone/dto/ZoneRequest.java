package com.coldchain.backend.Zone.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ZoneRequest(

        @NotNull(message = "Storage Unit ID is required")
        Long storageUnitId,

        @NotBlank(message = "Zone name is required")
        @Size(max = 150, message = "Zone name cannot exceed 150 characters")
        String name,

        @Size(max = 500, message = "Description cannot exceed 500 characters")
        String description

) {}