package com.keskin.warehouses.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CreateWarehouseRequestDto {

    @NotBlank(message = "Warehouse name cannot be blank")
    private String name;

    @NotBlank(message = "Location cannot be blank")
    private String location;

    @Min(value = 0, message = "Capacity cannot be negative")
    private Integer capacity;
}
