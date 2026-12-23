package com.example.productcatlogservice.services;

import com.example.productcatlogservice.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface ISearchService {
    Page<Product> searchProducts(String query, int pageSize, int pageNo);

}
