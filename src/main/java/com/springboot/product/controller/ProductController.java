package com.springboot.product.controller;

import com.springboot.product.dto.ProductDto;
import com.springboot.product.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "Product Rest Crud operation",
        description = "create , read ,update,delete oprations for Product Rest Api "
)
@RestController
@RequestMapping("/api/products")
public class ProductController {
//getProduct
    //createProduct

    @Autowired
    ProductService productService;

    @Operation(
            summary = "Create Product",
            description = "Rest Api to Create Product "
    )
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @PostMapping
    public ResponseEntity<ProductDto> createProduct(@RequestBody ProductDto productDto) {
        return new ResponseEntity<>(productService.createProduct(productDto), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Fetch All Product",
            description = "Rest Api to fetch All Product  "
    )
    //update Product
    @GetMapping()
    public List<ProductDto> getAllProduct() {
        return productService.getAllProducts();
    }

    @Operation(
            summary = " update Product by id",
            description = "Rest Api to Update  Product by productId  "
    )
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @PutMapping("/{id}")
    public ProductDto updateProduct(@PathVariable Long id, @RequestBody ProductDto productDto) {
        return productService.updateProductById(id, productDto);
    }

    @Operation(
            summary = "Fetch Product by id",
            description = "Rest Api to fetch Product by productId  "
    )
    //get product by id
    @GetMapping("/{id}")
    public ProductDto getProductById(@PathVariable Long id) {
        return productService.getProductById(id);
    }

    @Operation(
            summary = "Delete Product by id",
            description = "Rest Api to delete Product by productId  "
    )
    //delete product
    @PreAuthorize("hasAuthority('ROLE_SELLER')")
    @DeleteMapping("/{id}")
    public String deleteById(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }


}
