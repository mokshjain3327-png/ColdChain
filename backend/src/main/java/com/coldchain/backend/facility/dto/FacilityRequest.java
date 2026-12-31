
package com.coldchain.backend.facility.dto;

public record FacilityRequest(
        String name,
        String address,
        Long organizationId
) {
}
