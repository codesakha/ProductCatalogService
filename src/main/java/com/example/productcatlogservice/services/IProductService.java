package com.example.productcatlogservice.services;

import com.example.productcatlogservice.dtos.ProductDto;
import com.example.productcatlogservice.models.Product;

public interface IProductService {
    public Product getProductDetailsById(Long id);
    public Product replaceProduct(Long id, Product product);
    public Product createProduct(Product product);
}
