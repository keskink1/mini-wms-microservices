package com.keskin.products.mappers;

import com.keskin.products.dto.CreateProductRequestDto;
import com.keskin.products.dto.ProductDto;
import com.keskin.products.dto.UpdateProductRequestDto;
import com.keskin.products.dto.UpdateStockQuantityRequestDto;
import com.keskin.products.entities.Product;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    ProductDto entityToDto(Product product);

    Product createRequestToEntity(CreateProductRequestDto requestDto);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateRequestToEntity(UpdateProductRequestDto requestDto, @MappingTarget Product product);

    void updateStockQuantity(UpdateStockQuantityRequestDto requestDto, @MappingTarget Product product);
}
