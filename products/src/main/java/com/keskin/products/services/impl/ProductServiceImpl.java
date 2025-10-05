package com.keskin.products.services.impl;

import com.keskin.products.dto.CreateProductRequestDto;
import com.keskin.products.dto.ProductDto;
import com.keskin.products.dto.UpdateProductRequestDto;
import com.keskin.products.dto.UpdateStockQuantityRequestDto;
import com.keskin.products.entities.Product;
import com.keskin.products.exceptions.ResourceAlreadyExistsException;
import com.keskin.products.exceptions.ResourceNotFoundException;
import com.keskin.products.mappers.ProductMapper;
import com.keskin.products.repositories.ProductRepository;
import com.keskin.products.services.IProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class ProductServiceImpl implements IProductService {

    private final ProductMapper productMapper;
    private final ProductRepository productRepository;

    private void checkNameAvailabilityForCreate(String name) {
        if (productRepository.existsByName(name)) {
            throw new ResourceAlreadyExistsException("Product", "Name", name);
        }
    }

    private void checkNameAvailabilityForUpdate(String name, Long id) {
        if (productRepository.existsByNameAndIdNot(name, id)) {
            throw new ResourceAlreadyExistsException("Product", "Name", name);
        }
    }

    private Product findProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "ID", id.toString()));
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::entityToDto)
                .collect(Collectors.toList());
    }

    public List<ProductDto> getProductsByIds(List<Long> productIds) {
        List<Product> products = productRepository.findAllByIdIn(productIds);

        return products.stream()
                .map(productMapper::entityToDto)
                .collect(Collectors.toList());
    }


    @Override
    public ProductDto getProduct(Long id) {
        Product product = findProductById(id);
        return productMapper.entityToDto(product);
    }

    @Override
    public ProductDto addProduct(CreateProductRequestDto requestDto) {
        checkNameAvailabilityForCreate(requestDto.getName());
        Product product = productMapper.createRequestToEntity(requestDto);
        productRepository.save(product);
        return productMapper.entityToDto(product);
    }

    @Override
    public ProductDto updateProduct(Long id, UpdateProductRequestDto requestDto) {
        checkNameAvailabilityForUpdate(requestDto.getName(), id);
        Product product = findProductById(id);

        productMapper.updateRequestToEntity(requestDto, product);

        productRepository.save(product);
        return productMapper.entityToDto(product);
    }

    @Override
    public void deleteProduct(Long id) {
        Product product = findProductById(id);
        productRepository.delete(product);
    }

    @Override
    public ProductDto updateStockQuantity(Long id, UpdateStockQuantityRequestDto requestDto) {
        Product product = findProductById(id);

        productMapper.updateStockQuantity(requestDto, product);

        productRepository.save(product);
        return productMapper.entityToDto(product);
    }
}
