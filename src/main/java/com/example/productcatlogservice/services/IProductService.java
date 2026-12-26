package com.example.productcatlogservice.services;

import com.example.productcatlogservice.dtos.ProductDto;
import com.example.productcatlogservice.models.Product;

public interface IProductService {
    Product getProductDetailsById(Long id);
    Product replaceProduct(Long id, Product product);
    Product createProduct(Product product);
    Product getProductBasedOnUserRole(Long productId, Long userId);
}
