
package com.coldchain.backend.facility.dto;

import java.time.Instant;

public record FacilityResponse(
        Long id,
        String name,
        String address,
        Long organizationId,
        Instant createdAt
) {
}
