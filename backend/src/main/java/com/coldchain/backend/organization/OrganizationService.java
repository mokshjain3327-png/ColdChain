
package com.coldchain.backend.organization;

import com.coldchain.backend.organization.dto.OrganizationRequest;
import com.coldchain.backend.organization.dto.OrganizationResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class OrganizationService {

    private final OrganizationRepository organizationRepository;

    // Create Organization
    public OrganizationResponse createOrganization(OrganizationRequest request) {

        Organization organization = Organization.builder()
                .name(request.name().trim())
                .build();

        Organization savedOrganization =
                organizationRepository.save(organization);

        return mapToResponse(savedOrganization);
    }

    // Get All Organizations
    @Transactional(readOnly = true)
    public List<OrganizationResponse> getAllOrganizations() {

        return organizationRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Organization By ID
    @Transactional(readOnly = true)
    public OrganizationResponse getOrganizationById(Long id) {

        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Organization not found with ID: " + id));

        return mapToResponse(organization);
    }

    // Update Organization
    public OrganizationResponse updateOrganization(
            Long id,
            OrganizationRequest request) {

        Organization organization = organizationRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Organization not found with ID: " + id));

        organization.setName(request.name().trim());

        Organization updatedOrganization =
                organizationRepository.save(organization);

        return mapToResponse(updatedOrganization);
    }

    // Entity to Response DTO Mapping
    private OrganizationResponse mapToResponse(Organization organization) {

        return new OrganizationResponse(
                organization.getId(),
                organization.getName(),
                organization.getCreatedAt()
        );
    }
}
