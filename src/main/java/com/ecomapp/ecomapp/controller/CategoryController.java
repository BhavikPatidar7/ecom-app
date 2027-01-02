package com.ecomapp.ecomapp.controller;

import com.ecomapp.ecomapp.dto.category.CategoryRequest;
import com.ecomapp.ecomapp.dto.category.CategoryResponse;
import com.ecomapp.ecomapp.services.CategoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api")
@RequiredArgsConstructor
@Tag(name = "Category Api")
public class CategoryController {
    private final CategoryService categoryService;

    @PostMapping("admin/category/add")
    @Operation(summary = "add Category")
    public ResponseEntity<CategoryResponse> createCategory(@Valid @RequestBody CategoryRequest request){
        CategoryResponse category = categoryService.createCategory(request);
        return new ResponseEntity<>(category, HttpStatus.CREATED);
    }

    @PutMapping("admin/category/update/{id}")
    @Operation(summary = "update category")
    public ResponseEntity<CategoryResponse> updateCategory(@PathVariable Long id,@Valid @RequestBody CategoryRequest request){
        CategoryResponse category = categoryService.updateCategory(id, request);
        return new ResponseEntity<>(category, HttpStatus.OK);
    }


}
