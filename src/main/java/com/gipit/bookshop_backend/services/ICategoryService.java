package com.gipit.bookshop_backend.services;

import com.gipit.bookshop_backend.dto.Category.CategoryDTO;
import com.gipit.bookshop_backend.models.Category;

import java.util.List;

public interface ICategoryService {
    List<CategoryDTO> findAll();
    CategoryDTO store(String categoryName);
    Category getCategory(int categoryID);
    List<Category> finAllCategory(List<Integer> ids);
}
