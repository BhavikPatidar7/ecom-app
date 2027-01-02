package com.ecomapp.ecomapp.mapper;

import com.ecomapp.ecomapp.dto.product.ProductImageResponse;
import com.ecomapp.ecomapp.dto.product.ProductResponse;
import com.ecomapp.ecomapp.dto.product.ProductVariantResponse;
import com.ecomapp.ecomapp.entity.Product;
import com.ecomapp.ecomapp.entity.ProductImage;
import com.ecomapp.ecomapp.entity.ProductsVariants;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {
    public ProductResponse mapProductToProductResponse(Product product){
        ProductResponse response = new ProductResponse();

        response.setId(product.getId());
        response.setName(product.getName());
        response.setSlug(product.getSlug());
        response.setDescription(product.getDescription());
        response.setBrand(product.getBrand());
        response.setActive(product.getActive());
        response.setFeatured(product.getFeatured());

        if (product.getCategory() != null) {
            response.setCategoryId(product.getCategory().getId());
            response.setCategoryName(product.getCategory().getName());
        }

        response.setVariants(
                product.getVariants()
                        .stream()
                        .map(this::mapVariantToResponse)
                        .toList()
        );

        response.setImages(
                product.getImages()
                        .stream()
                        .map(this::mapImageToResponse)
                        .toList()
        );
        return response;
    }

    public ProductVariantResponse mapVariantToResponse(ProductsVariants variants){

        ProductVariantResponse response = new ProductVariantResponse();
        response.setId(variants.getId());
        response.setProduct(mapProductToProductResponse(variants.getProduct()));
        response.setSku(variants.getSku());
        response.setColor(variants.getColor());
        response.setSize(variants.getSize());
        response.setPrice(variants.getPrice());
        response.setMrp(variants.getMrp());
        response.setActive(variants.getActive());
        return response;
    }

    public ProductImageResponse mapImageToResponse(ProductImage image){
        ProductImageResponse response = new ProductImageResponse();
        response.setId(image.getId());
        response.setProduct(mapProductToProductResponse(image.getProduct()));
        response.setImageUrl(image.getImageUrl());
        response.setDisplayOrder(image.getDisplayOrder());
        response.setPrimaryImage(image.getPrimaryImage());
        return response;
    }

}
