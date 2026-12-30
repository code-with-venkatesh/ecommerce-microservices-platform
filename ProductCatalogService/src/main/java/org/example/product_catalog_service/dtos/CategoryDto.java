package org.example.product_catalog_service.dtos;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class CategoryDto {
    private String name;
    private Long id;
    private String description;
}
