package com.springboot.product.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductDto {
    //dto = me sensetive data hum show n krte hai
    private Long id;
    private String name;
    private String description;
    private Double price;
    private Long CategoryId;
}
