package org.example.product_catalog_service.services;

import org.example.product_catalog_service.models.Product;

public interface IProductService {
    Product getProductDetailsById(Long id);

    Product replaceProduct(Long id, Product inputProduct);

    Product createProduct(Product product);

    Product getProductBasedOnUserRole(Long productId, Long userId);
}
