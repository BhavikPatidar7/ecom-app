package com.ecomapp.ecomapp.mapper;

import com.ecomapp.ecomapp.dto.category.CategoryResponse;
import com.ecomapp.ecomapp.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public CategoryResponse mapCategoryToCategoryResponse(Category category){
        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setId(category.getId());
        categoryResponse.setName(category.getName());
        categoryResponse.setSlug(category.getSlug());
        categoryResponse.setDescription(category.getDescription());
        categoryResponse.setImageUrl(category.getImageUrl());
        categoryResponse.setActive(category.getActive());
        categoryResponse.setParentId(category.getParent() != null ? category.getParent().getId() : null );
        categoryResponse.setSubCategories(category.getSubCategories().stream().map(this::mapCategoryToCategoryResponse).toList());
        return categoryResponse;
    }

}
