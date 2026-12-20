package com.example.productcatlogservice.services;

import com.example.productcatlogservice.models.Product;
import com.example.productcatlogservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
@Primary
public class StorageProductService implements IProductService {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Product getProductDetailsById(Long id){
        Optional<Product> productOptional = productRepository.findById(id);
        return productOptional.orElse(null);
    }

    @Override
    public Product createProduct(Product product){
        Optional<Product> productOptional = productRepository.findById(product.getId());
        if (productOptional.isPresent()){
            throw new  RuntimeException("Product present with id "+product.getId());
        }

        return productRepository.save(product);
    }

    @Override
    public Product replaceProduct(Long id, Product product){
        Optional<Product> productOptional = productRepository.findById(id);
        if (productOptional.isEmpty()){
            throw new  RuntimeException("Product with id "+id+" does not exist");
        }

        product.setId(id);
        product.setLastUpdatedAt(new Date());
        return productRepository.save(product);
    }
}
