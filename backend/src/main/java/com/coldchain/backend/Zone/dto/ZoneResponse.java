package com.coldchain.backend.Zone.dto;

import java.time.Instant;

public record ZoneResponse(
        Long id,
        Long storageUnitId,
        String name,
        String description,
        Instant createdAt
) {}