package com.coldchain.backend.facility.dto;

public record FacilityUpdateRequest(
        String name,
        String address
) {
}