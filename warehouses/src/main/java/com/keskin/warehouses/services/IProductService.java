package com.keskin.warehouses.services;


import com.keskin.warehouses.dto.AddExistingProductToWarehouseRequestDto;
import com.keskin.warehouses.dto.product.ProductDetailsDto;
import com.keskin.warehouses.dto.product.ProductDto;

import java.util.List;

public interface IProductService {

    List<ProductDto> getProductsByWarehouse(Long warehouseId);

    ProductDetailsDto addExistingProductToWarehouse(AddExistingProductToWarehouseRequestDto dto);

}
