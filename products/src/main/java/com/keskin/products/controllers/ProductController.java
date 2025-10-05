package com.keskin.products.controllers;

import com.keskin.products.dto.*;
import com.keskin.products.services.IProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping(value = "/api/product", produces = MediaType.APPLICATION_JSON_VALUE + ";charset=UTF-8")
@Validated
public class ProductController {
    private final IProductService iProductService;

    public ProductController(IProductService iProductService) {
        this.iProductService = iProductService;
    }

    @Autowired
    private ProductPropertiesDto productPropertiesDto;

    @GetMapping("/fetchAll")
    public ResponseEntity<List<ProductDto>> fetchAllProducts() {
        List<ProductDto> products = iProductService.getAllProducts();
        return ResponseEntity.ok(products);
    }


    @GetMapping("/fetch")
    public ResponseEntity<ProductDto> getProduct(@RequestParam Long id) {
        ProductDto product = iProductService.getProduct(id);
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }


    @PostMapping("/create")
    public ResponseEntity<ProductDto> createProduct(@Valid @RequestBody CreateProductRequestDto requestDto) {
        ProductDto product = iProductService.addProduct(requestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ProductDto> updateProduct(@PathVariable Long id, @Valid @RequestBody UpdateProductRequestDto requestDto) {
        ProductDto product = iProductService.updateProduct(id, requestDto);
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        iProductService.deleteProduct(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductDto> updateStockQuantity(@PathVariable Long id, @Valid @RequestBody UpdateStockQuantityRequestDto requestDto) {
        ProductDto product = iProductService.updateStockQuantity(id, requestDto);
        return ResponseEntity.status(HttpStatus.OK).body(product);
    }


    @GetMapping("/contact-info")
    public ResponseEntity<ProductPropertiesDto> getContactInfo() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(productPropertiesDto);
    }

    @PostMapping("/fetchByIds")
    public ResponseEntity<List<ProductDto>> fetchProductsByIds(@RequestBody List<Long> productIds) {

        List<ProductDto> products = iProductService.getProductsByIds(productIds);
        return ResponseEntity.ok(products);
    }
}
