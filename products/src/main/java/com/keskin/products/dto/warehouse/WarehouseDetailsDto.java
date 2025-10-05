package com.keskin.products.dto.warehouse;

import com.keskin.products.dto.ProductDto;
import lombok.Data;

import java.util.List;

@Data
public class WarehouseDetailsDto {
    private WarehouseDto warehouseDto;
    private List<ProductDto> products;
}
