package com.keskin.warehouses.dto.product;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ProductDetailsDto {

    private Long warehouseId;

    @NotBlank(message = "Name can't be null or empty")
    private String warehouseName;

    @Min(value = 0, message = "Capacity cannot be negative")
    private Integer warehouseCapacity;

    @NotBlank(message = "Location can't be null or empty")
    private String warehouseLocation;

    private ProductDto productDto;
}
