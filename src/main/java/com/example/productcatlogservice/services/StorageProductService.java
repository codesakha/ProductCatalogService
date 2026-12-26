package com.example.productcatlogservice.services;

import com.example.productcatlogservice.dtos.FakeStoreProductDto;
import com.example.productcatlogservice.dtos.UserDto;
import com.example.productcatlogservice.models.Product;
import com.example.productcatlogservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;

@Service
@Primary
public class StorageProductService implements IProductService {

    private CommonApiService commonApiService;

    public StorageProductService(CommonApiService commonApiService) {
        this.commonApiService = commonApiService;
    }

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

    @Override
    public Product getProductBasedOnUserRole(Long productId, Long userId){
        Optional<Product> optionalProduct = productRepository.findById(productId);
        if (optionalProduct.isPresent()) {
            // call to user service to check role..
            UserDto userDto = commonApiService.callApi(
                    "http://userService/users/"+userId,
                    HttpMethod.GET,
                    null,
                    null,
                    UserDto.class
            ).block();

            System.out.println("Email Id from user service : " + userDto.getEmail());
        }

        return null;
    }
}
