package com.keskin.warehouses.controllers;

import com.keskin.warehouses.dto.AddExistingProductToWarehouseRequestDto;
import com.keskin.warehouses.dto.product.ProductDetailsDto;
import com.keskin.warehouses.dto.product.ProductDto;
import com.keskin.warehouses.services.IProductService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping(value = "/api/warehouse", produces = MediaType.APPLICATION_JSON_VALUE + ";charset=UTF-8")
@Validated
@AllArgsConstructor
public class WarehouseProductController {

    private IProductService iProductService;


    @GetMapping("/{warehouseId}/products")
    public ResponseEntity<List<ProductDto>> getProductsByWarehouse(@PathVariable Long warehouseId) {
        List<ProductDto> products = iProductService.getProductsByWarehouse(warehouseId);
        return ResponseEntity.ok(products);
    }

    @PostMapping("/addExistingProduct")
    public ResponseEntity<ProductDetailsDto> addExistingProductToWarehouse(
            @RequestBody AddExistingProductToWarehouseRequestDto requestDto) {

        ProductDetailsDto details = iProductService.addExistingProductToWarehouse(requestDto);
        return new ResponseEntity<>(details, HttpStatus.OK);
    }
}
