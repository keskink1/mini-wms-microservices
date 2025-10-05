package com.keskin.warehouses.controllers;


import com.keskin.warehouses.dto.CreateWarehouseRequestDto;
import com.keskin.warehouses.dto.UpdateWarehouseRequestDto;
import com.keskin.warehouses.dto.WarehouseDto;
import com.keskin.warehouses.dto.WarehousePropertiesDto;
import com.keskin.warehouses.services.IWarehouseService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping(value = "/api/warehouse", produces = MediaType.APPLICATION_JSON_VALUE + ";charset=UTF-8")
@Validated
public class WarehouseController {

    private final IWarehouseService iWarehouseService;

    public WarehouseController(IWarehouseService iWarehouseService) {
        this.iWarehouseService = iWarehouseService;
    }

    @Autowired
    private WarehousePropertiesDto warehousePropertiesDto;


    @GetMapping("/fetchAll")
    public ResponseEntity<List<WarehouseDto>> fetchAllWarehouses() {
        List<WarehouseDto> warehouseDto = iWarehouseService.getAllWarehouses();
        return ResponseEntity.ok(warehouseDto);
    }


    @GetMapping("/fetch")
    public ResponseEntity<WarehouseDto> getWarehouse(@RequestParam Long id){
        WarehouseDto warehouseDto = iWarehouseService.getWarehouse(id);
        return ResponseEntity.status(HttpStatus.OK).body(warehouseDto);
    }

    @PostMapping("/add")
    public ResponseEntity<WarehouseDto> addWarehouse(@Valid @RequestBody CreateWarehouseRequestDto requestDto){
        WarehouseDto warehouseDto = iWarehouseService.addWarehouse(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(warehouseDto);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<WarehouseDto> updateWarehouse(@PathVariable Long id, @Valid @RequestBody UpdateWarehouseRequestDto requestDto){
        WarehouseDto warehouseDto = iWarehouseService.updateWarehouse(id, requestDto);
        return ResponseEntity.status(HttpStatus.OK).body(warehouseDto);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteWarehouse(@PathVariable Long id){
        iWarehouseService.deleteWarehouse(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/contact-info")
    public ResponseEntity<WarehousePropertiesDto> getContactInfo() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(warehousePropertiesDto);
    }
}
