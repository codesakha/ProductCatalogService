package com.example.productcatlogservice.controllers;

import com.example.productcatlogservice.dtos.CategoryDto;
import com.example.productcatlogservice.dtos.ProductDto;
import com.example.productcatlogservice.models.Category;
import com.example.productcatlogservice.models.Product;
import com.example.productcatlogservice.services.IProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;

@WebMvcTest(ProductController.class)
public class ProductControllerMVCTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private IProductService productService;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void testProductDetailsByIdAPI_WithValidId_RunSuccessfully() throws Exception {
        //Arrange
        Long productId = 5L;
        Product expectedProduct = new Product();
        expectedProduct.setId(productId);
        expectedProduct.setName("Iphone 19");
        Category expectedCategory = new Category();
        expectedCategory.setId(1L);
        expectedProduct.setCategory(expectedCategory);
        when(productService.getProductDetailsById(productId)).thenReturn(expectedProduct);

        ProductDto productDto = new ProductDto();
        productDto.setId(5L);
        productDto.setName("Iphone 19");
        CategoryDto expectedCategoryDto = new CategoryDto();
        expectedCategoryDto.setId(1L);
        productDto.setCategory(expectedCategoryDto);

        String expectedResp = objectMapper.writeValueAsString(productDto);

        mockMvc.perform(get("/products/5")) //Act
                .andExpect(status().isOk()) // Verify
                .andExpect(content().string(expectedResp));
    }
}