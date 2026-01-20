package com.gipit.bookshop_backend.services.impl;

import com.gipit.bookshop_backend.dto.Category.CategoryDTO;
import com.gipit.bookshop_backend.exception.AppException;
import com.gipit.bookshop_backend.exception.ErrorCode;
import com.gipit.bookshop_backend.models.Category;
import com.gipit.bookshop_backend.repositories.CategoryRepository;
import com.gipit.bookshop_backend.services.ICategoryService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CategoryService implements ICategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper mapper;


    @Override
    public List<CategoryDTO> findAll() {
        List<Category> categories = categoryRepository.findAll();
        List<CategoryDTO> categoryDTOS = new ArrayList<>();
        for (Category category : categories) {
            categoryDTOS.add(mapper.map(category, CategoryDTO.class));
        }
        return categoryDTOS;
    }

    @Override
    public CategoryDTO store(String categoryName) {
        boolean categoryExist = categoryRepository.existsByCategoryName(categoryName);
        if(categoryExist){
            throw new AppException(ErrorCode.CATEGORY_EXISTS);
        }
        Category category = new Category();
        category.setCategoryName(categoryName);
        category = categoryRepository.save(category);
        return mapper.map(category, CategoryDTO.class);
    }

    @Override
    public Category getCategory(int categoryID) {
        return categoryRepository.findByCategoryId(categoryID)
                .orElseThrow(()-> new AppException(ErrorCode.CATEGORY_NOT_FOUND));
    }

    @Override
    public List<Category> finAllCategory(List<Integer> ids) {
        return categoryRepository.findAllByCategoryIdIn(ids);
    }
}
