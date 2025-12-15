package com.springboot.product.service;

import com.springboot.product.dto.CategoryDto;
import com.springboot.product.eception.CategoryAlreadyExistException;
import com.springboot.product.entity.Category;
import com.springboot.product.mapper.CategoryMapper;
import com.springboot.product.repository.CategoryRepository;
import com.springboot.product.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Service
public class CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;
    //create category
    //get all categories
    //get category by id
    //delete category
    //dto entity me save hoga so eske liye hume mapper used krna hoga



    public List<CategoryDto> getAllCategories() {
        return categoryRepository.findAll().stream().map(CategoryMapper::toCategoryDTO).toList();

    }

    public CategoryDto createCategory(CategoryDto categoryDto) {
        Optional<Category> optionalCategory=categoryRepository.findByName(categoryDto.getName());//chaeck not to create duplicate
        if(optionalCategory.isPresent()){
            throw new CategoryAlreadyExistException("Category"+categoryDto.getName()+" already exist!");
        }
        Category category = CategoryMapper.toCategoryEntity(categoryDto);// covert dto to entity
        category = categoryRepository.save(category);//because entity data store in database
        return CategoryMapper.toCategoryDTO(category); // back  entity to dto // dto used because we do not want to share sensitive personal data or data save to db

    }

    public CategoryDto getCategoryById(Long id) {
        Category category = categoryRepository.findById(id).orElseThrow(() -> new RuntimeException("Category not found!"));
        return CategoryMapper.toCategoryDTO(category);
    }

    public String deleteCategory(Long id){
        categoryRepository.deleteById(id);
        return "Category "+ id +" has been deleted";
    }
}


