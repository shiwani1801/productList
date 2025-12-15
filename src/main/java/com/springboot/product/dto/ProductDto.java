package com.springboot.product.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Schema(
        name = "Product",
        description = "It holds Product information along with their category"
)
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
