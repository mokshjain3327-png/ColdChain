
package com.coldchain.backend.facility;

import com.coldchain.backend.facility.dto.FacilityRequest;
import com.coldchain.backend.facility.dto.FacilityResponse;
import com.coldchain.backend.facility.dto.FacilityUpdateRequest;
import com.coldchain.backend.organization.Organization;
import com.coldchain.backend.organization.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class FacilityService {

    private final FacilityRepository facilityRepository;
    private final OrganizationRepository organizationRepository;

    // Create Facility
    public FacilityResponse createFacility(FacilityRequest request) {

        Organization organization = organizationRepository.findById(
                request.organizationId()
        ).orElseThrow(() -> new IllegalArgumentException(
                "Organization not found with ID: " + request.organizationId()
        ));

        Facility facility = Facility.builder()
                .name(request.name())
                .address(request.address())
                .organization(organization)
                .build();

        Facility savedFacility = facilityRepository.save(facility);

        return new FacilityResponse(
                savedFacility.getId(),
                savedFacility.getName(),
                savedFacility.getAddress(),
                savedFacility.getOrganization().getId(),
                savedFacility.getCreatedAt()
        );
    }

    // Get All Facilities
    @Transactional(readOnly = true)
    public List<FacilityResponse> getAllFacilities() {

        return facilityRepository.findAll()
                .stream()
                .map(facility -> new FacilityResponse(
                        facility.getId(),
                        facility.getName(),
                        facility.getAddress(),
                        facility.getOrganization().getId(),
                        facility.getCreatedAt()
                ))
                .toList();
    }

    // Get Facility By ID
    @Transactional(readOnly = true)
    public FacilityResponse getFacilityById(Long id) {

        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Facility not found with ID: " + id
                ));

        return new FacilityResponse(
                facility.getId(),
                facility.getName(),
                facility.getAddress(),
                facility.getOrganization().getId(),
                facility.getCreatedAt()
        );
    }

    // Update Facility
    public FacilityResponse updateFacility(
            Long id,
            FacilityUpdateRequest request
    ) {

        Facility facility = facilityRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Facility not found with ID: " + id
                ));

        facility.updateDetails(
                request.name(),
                request.address()
        );

        Facility updatedFacility = facilityRepository.save(facility);

        return new FacilityResponse(
                updatedFacility.getId(),
                updatedFacility.getName(),
                updatedFacility.getAddress(),
                updatedFacility.getOrganization().getId(),
                updatedFacility.getCreatedAt()
        );
    }
}
