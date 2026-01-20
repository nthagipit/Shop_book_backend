package com.gipit.bookshop_backend.controller;

import com.gipit.bookshop_backend.dto.Category.CategoryDTO;
import com.gipit.bookshop_backend.dto.request.CategoryRequest;
import com.gipit.bookshop_backend.dto.response.ApiResponse;
import com.gipit.bookshop_backend.services.ICategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/categories")
@CrossOrigin(origins = "http://localhost:3000")
public class CategoryController {

    @Autowired
    private ICategoryService categoryService;

    @GetMapping()
    public ApiResponse<List<CategoryDTO>> getAllCategories() {
        return ApiResponse.<List<CategoryDTO>>builder()
                .message("success")
                .data(categoryService.findAll())
                .build();
    }

    @PostMapping()
    public ApiResponse<CategoryDTO> storeCategory(@RequestBody CategoryRequest request) {
        return ApiResponse.<CategoryDTO>builder()
                .message("success")
                .data(categoryService.store(request.getCategoryName()))
                .build();
    }
}
