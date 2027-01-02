package com.ecomapp.ecomapp.services;

import com.ecomapp.ecomapp.dto.product.ProductImageRequest;
import com.ecomapp.ecomapp.dto.product.ProductRequest;
import com.ecomapp.ecomapp.dto.product.ProductResponse;
import com.ecomapp.ecomapp.dto.product.ProductVariantRequest;
import com.ecomapp.ecomapp.entity.Category;
import com.ecomapp.ecomapp.entity.Product;
import com.ecomapp.ecomapp.entity.ProductImage;
import com.ecomapp.ecomapp.entity.ProductsVariants;
import com.ecomapp.ecomapp.mapper.ProductMapper;
import com.ecomapp.ecomapp.repositories.CategoryRepository;
import com.ecomapp.ecomapp.repositories.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;
    public ProductResponse createProduct(ProductRequest request){
        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(()-> new RuntimeException("Category not found"));

        if(!Boolean.TRUE.equals(category.getActive())){
            throw new IllegalArgumentException("Cannot add product in inactive category");
        }
        Product product = new Product();
        product.setName(request.getName());
        product.setBrand(request.getBrand());
        product.setDescription(request.getDescription());
        product.setSlug(generateUniqueSlug(request.getName()));
        if(Boolean.TRUE.equals(request.getFeatured())){
            product.setFeatured(request.getFeatured());
        }
        for(ProductVariantRequest variantRequest: request.getVariants()){
            if(variantRequest.getMrp().compareTo(variantRequest.getPrice()) < 0){
                throw new IllegalArgumentException("MRP cannot be less then selling price");
            }

            ProductsVariants variant = new ProductsVariants();
            variant.setProduct(product);
            variant.setSku(generateSku(request.getBrand(), request.getName(), variantRequest.getColor(), variantRequest.getSize()));
            variant.setColor(variantRequest.getColor());
            variant.setSize(variantRequest.getSize());
            variant.setPrice(variantRequest.getPrice());
            variant.setMrp(variantRequest.getMrp());

            product.getVariants().add(variant);
        }

        if(request.getImages() != null){
            for (ProductImageRequest imageRequest : request.getImages()){
                ProductImage image = new ProductImage();
                image.setDisplayOrder(imageRequest.getDisplayOrder());
                image.setProduct(product);
                image.setImageUrl(imageRequest.getImageUrl());
                image.setPrimaryImage(Boolean.TRUE.equals(imageRequest.getPrimaryImage()));

                product.getImages().add(image);
            }
        }
        return productMapper.mapProductToProductResponse(productRepository.save(product));
    }
    private String generateSlug(String name){
        return  name.trim().toLowerCase().replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");
    }
    private String generateUniqueSlug(String name){
        String baseUrl = generateSlug(name);
        String slug = baseUrl;
        int counter = 1;
        while (productRepository.existsBySlug(slug)){
            slug = baseUrl + "-" + counter;
            counter++;
        }
        return slug;
    }

    private String generateSku(String brand, String productName, String colour, String size){
        return generateCode(brand) + " -" +
                generateCode(productName) + " -" +
                generateCode(colour) + " -" +
                generateCode(size);

    }

    private String generateCode(String value) {

        if (value == null || value.isBlank()) {
            return "GEN";
        }

        String code = value.trim()
                .toUpperCase()
                .replaceAll("[^A-Z0-9]", "");

        return code.length() > 3
                ? code.substring(0, 3)
                : code;
    }
}
