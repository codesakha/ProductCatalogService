package com.example.productcatlogservice.dtos;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class UserDto {
    private String email;
    private List<String> roles = new ArrayList<>();
}
