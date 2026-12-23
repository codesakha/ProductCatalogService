package com.example.productcatlogservice.controllers;

import com.example.productcatlogservice.dtos.SearchRequestDto;
import com.example.productcatlogservice.models.Product;
import com.example.productcatlogservice.services.ISearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/search")
public class SearchController {

    @Autowired
    private ISearchService searchService;

    @PostMapping
    public Page<Product> searchProducts(@RequestBody SearchRequestDto requestDto) {
        return searchService.searchProducts(requestDto.getQuery(), requestDto.getPageSize(), requestDto.getPageNo());
    }
}
