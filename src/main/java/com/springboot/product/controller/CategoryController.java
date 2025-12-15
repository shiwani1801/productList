package com.springboot.product.controller;

import com.springboot.product.dto.CategoryDto;
import com.springboot.product.eception.CategoryAlreadyExistException;
import com.springboot.product.service.CategoryService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
@AllArgsConstructor
public class CategoryController {
//we use AllArgsConstructor here so it will auto generate constructor this is constructor dependency injection

    private CategoryService categoryService;

    //getAllCategories
    @GetMapping
    public List<CategoryDto> getAllCategories() {
        return categoryService.getAllCategories();
    }
    //create category

    @PostMapping
    public ResponseEntity<?> CreateCategory(@RequestBody CategoryDto categoryDto) {
//manually handle exception using try catch insteed of this we can do it by globle exception
        //       try {
//           CategoryDto savedCategory = categoryService.createCategory(categoryDto);
//           return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
//       }catch (CategoryAlreadyExistException ex){
//           return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
//       }
        CategoryDto savedCategory = categoryService.createCategory(categoryDto);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedCategory);
    }
    //get category by id

    @GetMapping("/{id}")
    public CategoryDto getCategoryById(@PathVariable Long id) {
        return categoryService.getCategoryById(id);
    }
    //delete category

    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id){
        return categoryService.deleteCategory(id);
    }

}
