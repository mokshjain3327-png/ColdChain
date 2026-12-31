
package com.coldchain.backend.organization.dto;

import java.time.Instant;

public record OrganizationResponse(

        Long id,
        String name,
        Instant createdAt

) {
}
