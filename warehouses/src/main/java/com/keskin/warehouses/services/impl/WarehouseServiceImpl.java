package com.keskin.warehouses.services.impl;

import com.keskin.warehouses.dto.CreateWarehouseRequestDto;
import com.keskin.warehouses.dto.UpdateWarehouseRequestDto;
import com.keskin.warehouses.dto.WarehouseDto;
import com.keskin.warehouses.entities.Warehouse;
import com.keskin.warehouses.exceptions.ResourceAlreadyExistsException;
import com.keskin.warehouses.exceptions.ResourceNotFoundException;
import com.keskin.warehouses.mappers.WarehouseMapper;
import com.keskin.warehouses.repositories.WarehouseRepository;
import com.keskin.warehouses.services.IWarehouseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class WarehouseServiceImpl implements IWarehouseService {
    private final WarehouseMapper warehouseMapper;
    private final WarehouseRepository warehouseRepository;

    private void checkNameAvailabilityForCreate(String name) {
        if (warehouseRepository.existsByName(name)) {
            throw new ResourceAlreadyExistsException("Warehouse", "Name", name);
        }
    }

    private void checkNameAvailabilityForUpdate(String name, Long id) {
        if (warehouseRepository.existsByNameAndIdNot(name, id)) {
            throw new ResourceAlreadyExistsException("Warehouse", "Name", name);
        }
    }

    private Warehouse findWarehouseById(Long id) {
        return warehouseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Warehouse", "ID", id.toString()));
    }

    public List<WarehouseDto> getAllWarehouses() {
        return warehouseRepository.findAll()
                .stream()
                .map(warehouseMapper::entityToDto)
                .collect(Collectors.toList());
    }


    @Override
    public WarehouseDto getWarehouse(Long id) {
        Warehouse warehouse = findWarehouseById(id);
        return warehouseMapper.entityToDto(warehouse);
    }

    @Override
    public WarehouseDto addWarehouse(CreateWarehouseRequestDto requestDto) {
        checkNameAvailabilityForCreate(requestDto.getName());
        Warehouse warehouse = warehouseMapper.createWarehouseRequestToDto(requestDto);

        warehouseRepository.save(warehouse);
        return warehouseMapper.entityToDto(warehouse);
    }

    @Override
    public WarehouseDto updateWarehouse(Long id, UpdateWarehouseRequestDto requestDto) {
        checkNameAvailabilityForUpdate(requestDto.getName(), id);
        Warehouse warehouse = findWarehouseById(id);
        Warehouse updatedWarehouse = warehouseMapper.updateWarehouseRequestToDto(requestDto, warehouse);

        warehouseRepository.save(updatedWarehouse);
        return warehouseMapper.entityToDto(updatedWarehouse);
    }

    @Override
    public void deleteWarehouse(Long id) {
        Warehouse warehouse = findWarehouseById(id);
        warehouseRepository.delete(warehouse);
    }
}
