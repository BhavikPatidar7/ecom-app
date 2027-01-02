package com.ecomapp.ecomapp.services;

import com.ecomapp.ecomapp.dto.category.CategoryRequest;
import com.ecomapp.ecomapp.dto.category.CategoryResponse;
import com.ecomapp.ecomapp.entity.Category;
import com.ecomapp.ecomapp.mapper.CategoryMapper;
import com.ecomapp.ecomapp.repositories.CategoryRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Transactional
    public CategoryResponse createCategory(CategoryRequest request){
        Category category = new Category();
        category.setActive(true);
        category.setName(request.getName());
        category.setDescription(request.getDescription());
        category.setImageUrl(request.getImageUrl());

        if(request.getParentId() != null){
            Category parent = categoryRepository.findById(request.getParentId())
                    .orElseThrow(() -> new RuntimeException("Parent Id not found"));
            if(!Boolean.TRUE.equals(parent.getActive())){
                throw new IllegalArgumentException("Can not add category under inactive Parent category");
            }
            category.setParent(parent);
        }
        return categoryMapper.mapCategoryToCategoryResponse(categoryRepository.save(category));
    }

    public CategoryResponse updateCategory(Long id, CategoryRequest request){
        Category category = categoryRepository.findById(id).orElseThrow(
                ()-> new RuntimeException("Category not found")
        );
        category.setName(request.getName());
        category.setImageUrl(request.getImageUrl());
        category.setDescription(request.getDescription());

        if(request.getParentId() == null){
            category.setParent(null);
        }else {
            if(id.equals(request.getParentId())){
                throw new IllegalArgumentException("Category can not be its own parent");
            }

            Category parent = categoryRepository.findById(id).orElseThrow(()-> new RuntimeException("Parent category not found"));

            if(isDecedent(parent, category.getId())){
                throw new RuntimeException("Cannot move category under its descendant");
            }
            category.setParent(parent);
        }
        category.setSlug(generateUniqueSlug(request.getName()));
        return categoryMapper.mapCategoryToCategoryResponse(categoryRepository.save(category));
    }

    private boolean isDecedent(Category candidate, Long categoryId){
        Category current = candidate;

        while (current != null){
            if(current.getId().equals(categoryId)){
                return true;
            }
            current = current.getParent();
        }
        return false;
    }
    private String generateSlug(String name) {
        return name.trim()
                .toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
    }

    private String generateUniqueSlug(String name){
        String baseSlug = generateSlug(name);
        String slug = baseSlug;
        int counter = 1;
        while (categoryRepository.existsBySlug(slug)){
            slug = baseSlug + "-" + counter;
            counter++;
        }
        return slug;
    }
}
