package com.keskin.warehouses.mappers;

import com.keskin.warehouses.dto.CreateWarehouseRequestDto;
import com.keskin.warehouses.dto.UpdateWarehouseRequestDto;
import com.keskin.warehouses.dto.WarehouseDto;
import com.keskin.warehouses.dto.product.ProductDetailsDto;
import com.keskin.warehouses.dto.product.ProductDto;
import com.keskin.warehouses.entities.Warehouse;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface WarehouseMapper {
    WarehouseDto entityToDto(Warehouse warehouse);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Warehouse updateWarehouseRequestToDto(UpdateWarehouseRequestDto requestDto, @MappingTarget Warehouse warehouse);
    
    Warehouse createWarehouseRequestToDto(CreateWarehouseRequestDto requestDto);

    ProductDetailsDto dtoToProductDetailsDto(ProductDto productDto);

}
