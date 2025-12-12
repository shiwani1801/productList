package com.springboot.product.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto {

    private  Long id;
    private  String name;
    private List<ProductDto> products;// koi bhi category ho usme all product dekh sakte hai

}
