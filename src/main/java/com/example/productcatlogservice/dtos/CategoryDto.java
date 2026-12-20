package com.example.productcatlogservice.dtos;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
@Setter
@Getter
public class CategoryDto {
    private Long id;
    private String name;
    private String desc;
    private List<ProductDto> products;
}
