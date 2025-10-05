package com.keskin.products.services;

import com.keskin.products.dto.CreateProductRequestDto;
import com.keskin.products.dto.ProductDto;
import com.keskin.products.dto.UpdateProductRequestDto;
import com.keskin.products.dto.UpdateStockQuantityRequestDto;

import java.util.List;


public interface IProductService {
    List<ProductDto> getAllProducts();
    ProductDto getProduct(Long id);
    ProductDto addProduct(CreateProductRequestDto requestDto);
    ProductDto updateProduct(Long id, UpdateProductRequestDto requestDto);
    void deleteProduct(Long id);
    ProductDto updateStockQuantity(Long id, UpdateStockQuantityRequestDto requestDto);
    List<ProductDto> getProductsByIds(List<Long> productIds);
}
