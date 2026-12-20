package com.example.productcatlogservice.repository;

import com.example.productcatlogservice.models.Category;
import com.example.productcatlogservice.models.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@SpringBootTest
class CategoryRepositoryTest {
    @Autowired
    private CategoryRepository categoryRepository;

    @Test
    @Transactional
    public void testFetchType(){
        Optional<Category> category = categoryRepository.findById(5000L);

        Category obj = category.get();
        for (Product product: obj.getProducts()) {
            System.out.println("Product :: "+ product.getName());
        }
    }
}