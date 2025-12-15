package com.springboot.product.service;

import com.springboot.product.dto.ProductDto;
import com.springboot.product.eception.CategoryNotFoundException;
import com.springboot.product.entity.Category;
import com.springboot.product.entity.Product;
import com.springboot.product.mapper.ProductMapper;
import com.springboot.product.repository.CategoryRepository;
import com.springboot.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;


    public ProductDto createProduct(ProductDto productDto) {
        Category category = categoryRepository.findById(productDto.getCategoryId())
                .orElseThrow(() -> new CategoryNotFoundException("Category id"+productDto.getCategoryId()+" not found!"));
//dto ->entity
        //dto is not save in db we save entity only

        Product produtEntity = ProductMapper.toProdutEntity(productDto, category);

        produtEntity = productRepository.save(produtEntity);

        //entity to dto
        return ProductMapper.toProductDto(produtEntity);
    }
    public List<ProductDto> getAllProducts(){
        return productRepository.findAll().stream().map(ProductMapper::toProductDto).toList();
    }

    public ProductDto getProductById(Long id){
        Product product=productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
   return ProductMapper.toProductDto(product);
    }

    public String deleteProduct(Long id){
        productRepository.deleteById(id);
        return "Product "+ id +" has been deleted";

    }


    public ProductDto updateProductById(Long id, ProductDto productDto) {
  Product product=productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));

  Category category=categoryRepository.findById(productDto.getCategoryId()).orElseThrow(()->new RuntimeException("category not found"));
  product.setName(productDto.getName());
  product.setDescription(productDto.getDescription());
  product.setPrice(productDto.getPrice());
  product.setCategory(category);
  productRepository.save(product);
  return ProductMapper.toProductDto(product);
    }
}
