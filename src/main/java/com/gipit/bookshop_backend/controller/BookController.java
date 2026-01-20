package com.gipit.bookshop_backend.controller;

import com.gipit.bookshop_backend.dto.Book.BookDTO;
import com.gipit.bookshop_backend.dto.Book.BookSummaryDTO;
import com.gipit.bookshop_backend.dto.request.CreateBookRequest;
import com.gipit.bookshop_backend.dto.request.RecommendationRequest;
import com.gipit.bookshop_backend.dto.response.ApiResponse;
import com.gipit.bookshop_backend.exception.ValidationException;
import com.gipit.bookshop_backend.services.IBookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.MediaType;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("${api.prefix}/books")
@CrossOrigin(origins = "http://localhost:3000", allowedHeaders = "*")
public class BookController {

    @Autowired
    private IBookService bookService;

    @GetMapping
    public ApiResponse<Map<String,Object>> getAllBook(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size){
        var rs= bookService.getAllBooks(page,size);
        Map<String, Object> map= new HashMap<>();
        map.put("content",rs.getContent());
        map.put("currentPage",rs.getNumber());
        map.put("totalPages",rs.getTotalPages());
        map.put("totalCount",rs.getTotalElements());
        map.put("size",rs.getSize());
        return ApiResponse.<Map<String,Object>>builder()
                .message("Success")
                .data(map)
                .build();
    }
    @GetMapping("/recommend")
    public ApiResponse<List<BookSummaryDTO>> getRecommendBook(@RequestParam int authorID,@RequestParam int bookID,@RequestParam List<Integer> categories){
        RecommendationRequest request= RecommendationRequest.builder()
                .authorID(authorID)
                .bookID(bookID)
                .categories(categories)
                .build();
        List<BookSummaryDTO> rs=bookService.getRecommendBooks(request);
        return ApiResponse.<List<BookSummaryDTO>>builder()
                .message("Success")
                .data(rs)
                .build();
    }
    @GetMapping("/search")
    public ApiResponse<Map<String, Object>> getBooksByName(@RequestParam String q,
                                                           @RequestParam(defaultValue = ("0")) int page,
                                                           @RequestParam(defaultValue = ("16")) int size,
                                                           @RequestParam(required = false) List<Integer> categoryId){
        Page<BookSummaryDTO> rs=bookService.getBookBySearch(q,categoryId, page,size);
        Map<String, Object> map= new HashMap<>();
        map.put("content",rs.getContent());
        map.put("currentPage",rs.getNumber());
        map.put("totalPages",rs.getTotalPages());
        map.put("totalCount",rs.getTotalElements());
        map.put("size",rs.getSize());


        return ApiResponse.<Map<String,Object>>builder()
                .message("Success")
                .data(map)
                .build();
    }

    @GetMapping("/search-categories")
    public ApiResponse<Map<String,Object>> getBooksByCategory(@RequestParam List<Integer> categoryId,
                                                                @RequestParam(defaultValue = ("0")) int page,
                                                                @RequestParam(defaultValue = ("10")) int size
                                                                ){
        Page<BookSummaryDTO> res = bookService.getBookByCategories(categoryId,page,size);
        Map<String, Object> map= new HashMap<>();
        map.put("content", res.getContent());
        map.put("currentPage", res.getNumber());
        map.put("totalPages",res.getTotalPages());
        map.put("totalCount", res.getTotalElements());
        map.put("size", res.getSize());

        return ApiResponse.<Map<String, Object>>builder()
                .message("Success")
                .data(map)
                .build();
    }

    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ApiResponse<BookDTO> createBook(
            @Valid @ModelAttribute CreateBookRequest createBookRequest,
            BindingResult bindingResult
            ){
        if(bindingResult.hasErrors()){
            throw new ValidationException(bindingResult);
        }

        return ApiResponse.<BookDTO>builder()
                .message("Success")
                .data(bookService.createBook(createBookRequest))
                .build();
    }

    @GetMapping("/{bookID}")
    public ApiResponse<BookDTO> getBookById(@PathVariable int bookID){
        return ApiResponse.<BookDTO>builder()
                .message("Success")
                .data(bookService.getBookById(bookID))
                .build();
    }
}
