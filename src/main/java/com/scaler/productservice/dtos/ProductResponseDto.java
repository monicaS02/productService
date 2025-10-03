package com.scaler.productservice.dtos;

import com.scaler.productservice.models.Category;
import com.scaler.productservice.models.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductResponseDto {
    private Long id;

    private String title;

    private String description;

    private Double price;

    private String imageUrl;

    private String categoryName;

    public static ProductResponseDto from(Product product) {
        ProductResponseDto dto = new ProductResponseDto();
        dto.id = product.getId();
        dto.title = product.getTitle();
        dto.description = product.getDescription();
        dto.price = product.getPrice();
        dto.imageUrl = product.getImageUrl();
        dto.categoryName = product.getCategory().getName();
        return dto;
    }
}
