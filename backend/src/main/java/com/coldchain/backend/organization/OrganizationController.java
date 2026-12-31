
package com.coldchain.backend.organization;

import com.coldchain.backend.organization.dto.OrganizationRequest;
import com.coldchain.backend.organization.dto.OrganizationResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/organizations")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationService organizationService;

    // Create Organization
    @PostMapping("create")
    public ResponseEntity<OrganizationResponse> createOrganization(
            @Valid @RequestBody OrganizationRequest request) {

        OrganizationResponse response =
                organizationService.createOrganization(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get All Organizations
    @GetMapping
    public ResponseEntity<List<OrganizationResponse>> getAllOrganizations() {

        List<OrganizationResponse> response =
                organizationService.getAllOrganizations();

        return ResponseEntity.ok(response);
    }

    // Get Organization By ID
    @GetMapping("/{id}")
    public ResponseEntity<OrganizationResponse> getOrganizationById(
            @PathVariable Long id) {

        OrganizationResponse response =
                organizationService.getOrganizationById(id);

        return ResponseEntity.ok(response);
    }

    // Update Organization
    @PutMapping("/{id}")
    public ResponseEntity<OrganizationResponse> updateOrganization(
            @PathVariable Long id,
            @Valid @RequestBody OrganizationRequest request) {

        OrganizationResponse response =
                organizationService.updateOrganization(id, request);

        return ResponseEntity.ok(response);
    }
}
