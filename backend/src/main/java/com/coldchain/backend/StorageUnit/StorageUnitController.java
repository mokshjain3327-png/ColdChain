
package com.coldchain.backend.StorageUnit;

import com.coldchain.backend.StorageUnit.dto.StorageUnitRequest;
import com.coldchain.backend.StorageUnit.dto.StorageUnitResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/storage-units")
@RequiredArgsConstructor
public class StorageUnitController {

    private final StorageUnitService storageUnitService;

    // Create Storage Unit
    @PostMapping("/create")
    public ResponseEntity<StorageUnitResponse> createStorageUnit(
            @Valid @RequestBody StorageUnitRequest request) {

        StorageUnitResponse response =
                storageUnitService.createStorageUnit(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // Get All Storage Units
    @GetMapping
    public ResponseEntity<List<StorageUnitResponse>> getAllStorageUnits() {

        List<StorageUnitResponse> response =
                storageUnitService.getAllStorageUnits();

        return ResponseEntity.ok(response);
    }

    // Get Storage Unit By ID
    @GetMapping("/{id}")
    public ResponseEntity<StorageUnitResponse> getStorageUnitById(
            @PathVariable Long id) {

        StorageUnitResponse response =
                storageUnitService.getStorageUnitById(id);

        return ResponseEntity.ok(response);
    }

    // Get Storage Units By Facility
    @GetMapping("/facility/{facilityId}")
    public ResponseEntity<List<StorageUnitResponse>> getStorageUnitsByFacility(
            @PathVariable Long facilityId) {

        List<StorageUnitResponse> response =
                storageUnitService.getStorageUnitsByFacility(facilityId);

        return ResponseEntity.ok(response);
    }

    // Update Storage Unit
    @PutMapping("/{id}")
    public ResponseEntity<StorageUnitResponse> updateStorageUnit(
            @PathVariable Long id,
            @Valid @RequestBody StorageUnitRequest request) {

        StorageUnitResponse response =
                storageUnitService.updateStorageUnit(id, request);

        return ResponseEntity.ok(response);
    }
}
