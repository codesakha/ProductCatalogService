package com.example.productcatlogservice.controllers;

import com.example.productcatlogservice.dtos.CategoryDto;
import com.example.productcatlogservice.dtos.ProductDto;
import com.example.productcatlogservice.models.Category;
import com.example.productcatlogservice.models.Product;
import com.example.productcatlogservice.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private IProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<ProductDto> getProductDetailsById(@PathVariable("id") Long productId){

        if(productId <= 0L){
            throw  new IllegalArgumentException("Please enter correct Product ID...");
        }

        Product product = productService.getProductDetailsById(productId);

        if(product == null) return new ResponseEntity<>(HttpStatus.BAD_REQUEST);

        ProductDto productDto = productToDto(product);

        return new ResponseEntity<>(productDto, HttpStatus.OK);
    }

    @GetMapping("/{productId}/{userId}")
    public ProductDto getProductBaseOnUserRole(@PathVariable Long productId, @PathVariable Long userId) {
        Product product = productService.getProductBasedOnUserRole(productId, userId);
        ProductDto productDto = productToDto(product);
        return productDto;
    }


    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto dto){
        Product product = dtoToProduct(dto);
        Product outPut = productService.createProduct(product);

        ProductDto productDto = productToDto(outPut);
        return new ResponseEntity<>(productDto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDto> replaceProduct(@PathVariable("id") Long id, @RequestBody ProductDto dto){
        Product product = dtoToProduct(dto);
        product.setId(id);
        Product outPut = productService.replaceProduct(id, product);

        ProductDto productDto = productToDto(outPut);
        return new ResponseEntity<>(productDto, HttpStatus.OK);
    }

    private Product dtoToProduct(ProductDto dto){
        Product product = new Product();

        product.setId(dto.getId());
        product.setName(dto.getName());
        product.setDescription(dto.getDesc());
        product.setImageUrl(dto.getImageUrl());
        product.setPrice(dto.getPrice());

        CategoryDto categoryDto = dto.getCategory();

        Category category = new Category();
        category.setId(categoryDto.getId());
        category.setName(categoryDto.getName());
        category.setDescription(categoryDto.getDesc());

        product.setCategory(category);
        return product;
    }

    private ProductDto productToDto(Product product){
        ProductDto productDto = new ProductDto();
        productDto.setId(product.getId());
        productDto.setName(product.getName());
        productDto.setDesc(product.getDescription());
        productDto.setImageUrl(product.getImageUrl());
        productDto.setPrice(product.getPrice());

        Category category = product.getCategory();
        CategoryDto categoryDto = new CategoryDto();
        categoryDto.setId(category.getId());
        categoryDto.setName(category.getName());
        category.setDescription(categoryDto.getDesc());

        productDto.setCategory(categoryDto);
        return productDto;



    }
}