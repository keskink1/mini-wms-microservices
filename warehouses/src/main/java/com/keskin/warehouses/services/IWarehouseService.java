package com.keskin.warehouses.services;

import com.keskin.warehouses.dto.CreateWarehouseRequestDto;
import com.keskin.warehouses.dto.UpdateWarehouseRequestDto;
import com.keskin.warehouses.dto.WarehouseDto;

import java.util.List;


public interface IWarehouseService {
    List<WarehouseDto> getAllWarehouses();
    WarehouseDto getWarehouse(Long id);
    WarehouseDto addWarehouse(CreateWarehouseRequestDto requestDto);
    WarehouseDto updateWarehouse(Long id, UpdateWarehouseRequestDto requestDto);
    void deleteWarehouse(Long id);
}
