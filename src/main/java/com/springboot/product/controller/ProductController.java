package com.springboot.product.controller;

import com.springboot.product.dto.ProductDto;
import com.springboot.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
//getProduct
    //createProduct

    @Autowired
    ProductService productService;

    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto) {
        return new ResponseEntity<>(productService.createProduct(productDto), HttpStatus.CREATED);
    }

    //update Product
    @GetMapping()
    public List<ProductDto> getAllProduct() {
        return productService.getAllProducts();
    }

    @PutMapping("/{id}")
    public ProductDto updateProduct(@PathVariable Long id, @RequestBody ProductDto productDto) {
        return productService.updateProductById(id, productDto);
    }

    //get product by id
    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    //delete product
    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }


}
