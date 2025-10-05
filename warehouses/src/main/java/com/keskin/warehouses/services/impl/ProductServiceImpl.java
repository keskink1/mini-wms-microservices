package com.keskin.warehouses.services.impl;

import com.keskin.warehouses.dto.AddExistingProductToWarehouseRequestDto;
import com.keskin.warehouses.dto.product.ProductDetailsDto;
import com.keskin.warehouses.dto.product.ProductDto;
import com.keskin.warehouses.entities.Warehouse;
import com.keskin.warehouses.mappers.WarehouseMapper;
import com.keskin.warehouses.repositories.WarehouseRepository;
import com.keskin.warehouses.services.IProductService;
import com.keskin.warehouses.services.client.ProductsFeignClient;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;


@Service
@RequiredArgsConstructor
@Transactional
public class ProductServiceImpl implements IProductService {

    private final WarehouseRepository warehouseRepository;
    private final ProductsFeignClient productsFeignClient;


    @Override
    @Transactional
    public ProductDetailsDto addExistingProductToWarehouse(AddExistingProductToWarehouseRequestDto dto) {

        ResponseEntity<ProductDto> response = productsFeignClient.getProduct(dto.getProductId());
        ProductDto product = response.getBody();

        if (product == null) {
            throw new RuntimeException("Product with ID " + dto.getProductId() + " not found in Products service.");
        }

        Warehouse warehouse = warehouseRepository.findById(dto.getWarehouseId())
                .orElseThrow(() -> new RuntimeException("Warehouse not found"));

        List<Long> updatedProductIds = new ArrayList<>(warehouse.getProductIds());

        if (!updatedProductIds.contains(dto.getProductId())) {
            updatedProductIds.add(dto.getProductId());
            warehouse.setProductIds(updatedProductIds);

            warehouseRepository.saveAndFlush(warehouse);
        }

        ProductDetailsDto details = new ProductDetailsDto();
        details.setWarehouseId(warehouse.getId());
        details.setWarehouseName(warehouse.getName());
        details.setWarehouseCapacity(warehouse.getCapacity());
        details.setWarehouseLocation(warehouse.getLocation());
        details.setProductDto(product);

        return details;
    }



    @Override
    public List<ProductDto> getProductsByWarehouse(Long warehouseId) {

        Warehouse warehouse = warehouseRepository.findById(warehouseId)
                .orElseThrow(() -> new RuntimeException("Warehouse not found with ID: " + warehouseId));

        List<Long> productIds = warehouse.getProductIds();

        if (productIds.isEmpty()) {
            return Collections.emptyList();
        }

        try {
            ResponseEntity<List<ProductDto>> response = productsFeignClient.fetchProductsByIds(productIds);

            return Optional.ofNullable(response.getBody())
                    .orElse(Collections.emptyList());

        } catch (Exception e) {
            System.err.println("Products servisi ile iletişim hatası: " + e.getMessage());

            return Collections.emptyList();
        }
    }
}
