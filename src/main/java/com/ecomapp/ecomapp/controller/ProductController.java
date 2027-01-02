package com.ecomapp.ecomapp.controller;

import com.ecomapp.ecomapp.dto.product.ProductRequest;
import com.ecomapp.ecomapp.dto.product.ProductResponse;
import com.ecomapp.ecomapp.services.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("product")
@RequiredArgsConstructor
@Tag(name = "Product Apis")
public class ProductController {
    private final ProductService productService;

    @PostMapping("add")
    @Operation(summary = "add Product")
    public ResponseEntity<ProductResponse> addProduct(@Valid @RequestBody ProductRequest request){
        ProductResponse product = productService.createProduct(request);
        return new ResponseEntity<>(product, HttpStatus.CREATED);
    }
}
