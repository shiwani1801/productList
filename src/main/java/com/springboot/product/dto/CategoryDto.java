package com.springboot.product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
@Schema(
        name = "Category",
        description = "It holds Category information along with their products"
)
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CategoryDto {

    private  Long id;
    private  String name;
    private List<ProductDto> products;// koi bhi category ho usme all product dekh sakte hai

}
