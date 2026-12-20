package com.example.productcatlogservice.controllers;

import com.example.productcatlogservice.dtos.ProductDto;
import com.example.productcatlogservice.models.Category;
import com.example.productcatlogservice.models.Product;
import com.example.productcatlogservice.services.IProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;

@SpringBootTest
class ProductControllerTest {
    @Autowired
    private ProductController productController;

    @MockitoBean
    private IProductService productService;

    @Test
    public void testGetProductDtlById_WithValidProductId_ReturnSuccessfully(){
        //Arrange
        Long productId = 5L;
        Product expectedProduct = new Product();
        expectedProduct.setId(productId);
        expectedProduct.setName("Iphone 19");
        Category expectedCategory = new Category();
        expectedCategory.setId(1L);
        expectedProduct.setCategory(expectedCategory);

        when(productService.getProductDetailsById(productId)).thenReturn(expectedProduct);

        //Act
        ResponseEntity<ProductDto> actualProduct = productController.getProductDetailsById(productId);

        //Assert
        assertNotNull(actualProduct);
        assertNotNull(actualProduct.getBody());
        assertEquals(HttpStatus.OK, actualProduct.getStatusCode());
        assertEquals(productId, actualProduct.getBody().getId());
        assertEquals("Iphone 19", actualProduct.getBody().getName());

        verify(productService, times(1)).getProductDetailsById(productId);
    }

    @Test
    public void testGetProductDtlById_WithZeroId_ResultInIllegalArgumentException() {
        // Arrange
        Long productId = 0L;

        // Act
        Exception exception = assertThrows(IllegalArgumentException.class, ()-> productController.getProductDetailsById(productId));

        // Assert
        assertEquals("Please enter correct Product ID...", exception.getMessage());
    }
}