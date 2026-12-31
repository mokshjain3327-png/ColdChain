package com.coldchain.backend.facility.controller;

import com.coldchain.backend.facility.FacilityRepository;
import com.coldchain.backend.facility.FacilityService;
import com.coldchain.backend.facility.dto.FacilityRequest;
import com.coldchain.backend.facility.dto.FacilityResponse;
import com.coldchain.backend.facility.dto.FacilityUpdateRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facilities")
@RequiredArgsConstructor
public class FacilityController {
    private final FacilityService facilityService;

    @PostMapping("/create")
    public ResponseEntity<FacilityResponse> createFacility(@RequestBody FacilityRequest facilityRequest){
        FacilityResponse  response=facilityService.createFacility(facilityRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping()
    public ResponseEntity<List<FacilityResponse>> getAllFacilities(){
        List<FacilityResponse> response=facilityService.getAllFacilities();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacilityResponse> getFacilityById(@PathVariable Long id){
        FacilityResponse response=facilityService.getFacilityById(id);
        return ResponseEntity.ok(response);
    }

    // Update Facility
    @PutMapping("/{id}")
    public ResponseEntity<FacilityResponse> updateFacility(
            @PathVariable Long id,
            @RequestBody FacilityUpdateRequest request
    ) {

        FacilityResponse response = facilityService.updateFacility(id, request);

        return ResponseEntity.ok(response);
    }


}
