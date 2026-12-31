package com.coldchain.backend.Zone;

import com.coldchain.backend.Zone.dto.ZoneRequest;
import com.coldchain.backend.Zone.dto.ZoneResponse;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/zones")
@RequiredArgsConstructor
public class ZoneController {

    private final ZoneService zoneService;

    @PostMapping("/create")
    public ResponseEntity<ZoneResponse> createZone(
            @Valid @RequestBody ZoneRequest request) {

        ZoneResponse response = zoneService.createZone(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<ZoneResponse>> getAllZones() {

        return ResponseEntity.ok(zoneService.getAllZones());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ZoneResponse> getZoneById(
            @PathVariable Long id) {

        return ResponseEntity.ok(zoneService.getZoneById(id));
    }

    @GetMapping("/storage-unit/{storageUnitId}")
    public ResponseEntity<List<ZoneResponse>> getZonesByStorageUnit(
            @PathVariable Long storageUnitId) {

        return ResponseEntity.ok(
                zoneService.getZonesByStorageUnit(storageUnitId)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ZoneResponse> updateZone(
            @PathVariable Long id,
            @Valid @RequestBody ZoneRequest request) {

        return ResponseEntity.ok(
                zoneService.updateZone(id, request)
        );
    }
}