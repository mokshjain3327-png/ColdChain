
package com.coldchain.backend.StorageUnit;

import com.coldchain.backend.facility.Facility;
import com.coldchain.backend.facility.FacilityRepository;
import com.coldchain.backend.StorageUnit.dto.StorageUnitRequest;
import com.coldchain.backend.StorageUnit.dto.StorageUnitResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class StorageUnitService {

    private final StorageUnitRepository storageUnitRepository;
    private final FacilityRepository facilityRepository;

    // Create Storage Unit
    public StorageUnitResponse createStorageUnit(
            StorageUnitRequest request) {

        Facility facility = facilityRepository.findById(request.facilityId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Facility not found with ID: " + request.facilityId()
                        ));

        StorageUnit storageUnit = StorageUnit.builder()
                .facility(facility)
                .name(request.name().trim())
                .unitType(request.unitType())
                .build();

        StorageUnit savedStorageUnit =
                storageUnitRepository.save(storageUnit);

        return mapToResponse(savedStorageUnit);
    }

    // Get All Storage Units
    @Transactional(readOnly = true)
    public List<StorageUnitResponse> getAllStorageUnits() {

        return storageUnitRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Get Storage Unit By ID
    @Transactional(readOnly = true)
    public StorageUnitResponse getStorageUnitById(Long id) {

        StorageUnit storageUnit = storageUnitRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Storage Unit not found with ID: " + id
                        ));

        return mapToResponse(storageUnit);
    }

    // Get Storage Units By Facility
    @Transactional(readOnly = true)
    public List<StorageUnitResponse> getStorageUnitsByFacility(
            Long facilityId) {

        if (!facilityRepository.existsById(facilityId)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Facility not found with ID: " + facilityId
            );
        }

        return storageUnitRepository
                .findAllByFacility_Id(facilityId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // Update Storage Unit
    public StorageUnitResponse updateStorageUnit(
            Long id,
            StorageUnitRequest request) {

        StorageUnit storageUnit = storageUnitRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Storage Unit not found with ID: " + id
                        ));

        Facility facility = facilityRepository.findById(request.facilityId())
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Facility not found with ID: " + request.facilityId()
                        ));

        storageUnit.setFacility(facility);
        storageUnit.setName(request.name().trim());
        storageUnit.setUnitType(request.unitType());

        StorageUnit updatedStorageUnit =
                storageUnitRepository.save(storageUnit);

        return mapToResponse(updatedStorageUnit);
    }

    // Entity To Response DTO
    private StorageUnitResponse mapToResponse(
            StorageUnit storageUnit) {

        return new StorageUnitResponse(
                storageUnit.getId(),
                storageUnit.getFacility().getId(),
                storageUnit.getName(),
                storageUnit.getUnitType(),
                storageUnit.getCreatedAt()
        );
    }
}
