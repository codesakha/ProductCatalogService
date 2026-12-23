package com.example.productcatlogservice.services;

import com.example.productcatlogservice.models.Product;
import com.example.productcatlogservice.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SearchService implements ISearchService  {

    @Autowired
    private ProductRepository productRepository;

    @Override
    public Page<Product> searchProducts(String query, int pageSize, int pageNo){
        Sort sortByIdDesc = Sort.by("id").descending();
        Sort sortByPriceDesc = Sort.by("price").descending();
        Sort sort = sortByPriceDesc.and(sortByIdDesc);

        Pageable pageable = PageRequest.of(0, 10, sort);


        return productRepository.findByName(query, pageable);
    }
}
