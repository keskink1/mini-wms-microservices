package com.keskin.warehouses.dto;

import lombok.Data;

@Data
public class AddExistingProductToWarehouseRequestDto {
    private Long productId;
    private Long warehouseId;
}
