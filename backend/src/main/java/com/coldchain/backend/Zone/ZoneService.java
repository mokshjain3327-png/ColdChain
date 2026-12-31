package com.coldchain.backend.Zone;

import com.coldchain.backend.StorageUnit.StorageUnit;
import com.coldchain.backend.StorageUnit.StorageUnitRepository;
import com.coldchain.backend.Zone.dto.ZoneRequest;
import com.coldchain.backend.Zone.dto.ZoneResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ZoneService {

    private final ZoneRepository zoneRepository;
    private final StorageUnitRepository storageUnitRepository;

    public ZoneResponse createZone(ZoneRequest request) {

        StorageUnit storageUnit = storageUnitRepository.findById(request.storageUnitId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Storage Unit not found with ID: " + request.storageUnitId()
                ));

        Zone zone = Zone.builder()
                .storageUnit(storageUnit)
                .name(request.name().trim())
                .description(request.description())
                .build();

        Zone savedZone = zoneRepository.save(zone);

        return mapToResponse(savedZone);
    }

    @Transactional(readOnly = true)
    public List<ZoneResponse> getAllZones() {

        return zoneRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ZoneResponse getZoneById(Long id) {

        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Zone not found with ID: " + id
                ));

        return mapToResponse(zone);
    }

    @Transactional(readOnly = true)
    public List<ZoneResponse> getZonesByStorageUnit(Long storageUnitId) {

        if (!storageUnitRepository.existsById(storageUnitId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Storage Unit not found with ID: " + storageUnitId
            );
        }

        return zoneRepository.findAllByStorageUnit_Id(storageUnitId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    public ZoneResponse updateZone(Long id, ZoneRequest request) {

        Zone zone = zoneRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Zone not found with ID: " + id
                ));

        StorageUnit storageUnit = storageUnitRepository.findById(request.storageUnitId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Storage Unit not found with ID: " + request.storageUnitId()
                ));

        zone.setStorageUnit(storageUnit);
        zone.setName(request.name().trim());
        zone.setDescription(request.description());

        Zone updatedZone = zoneRepository.save(zone);

        return mapToResponse(updatedZone);
    }

    private ZoneResponse mapToResponse(Zone zone) {

        return new ZoneResponse(
                zone.getId(),
                zone.getStorageUnit().getId(),
                zone.getName(),
                zone.getDescription(),
                zone.getCreatedAt()
        );
    }
}