package com.gipit.bookshop_backend.controller;

import com.gipit.bookshop_backend.dto.Author.AuthorSummaryDTO;
import com.gipit.bookshop_backend.dto.request.CreateAuthorRequest;
import com.gipit.bookshop_backend.dto.response.ApiResponse;
import com.gipit.bookshop_backend.services.IAuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/authors")
@CrossOrigin(origins = "http://localhost:3000")
public class AuthorController {

    @Autowired
    private IAuthorService authorService;

    @GetMapping
    public ApiResponse<List<AuthorSummaryDTO>> getAllAuthor(){
        List<AuthorSummaryDTO> authors = authorService.getAllAuthors();
        return ApiResponse.<List<AuthorSummaryDTO>>builder()
                .message("success")
                .data(authors)
                .build();
    }
    @PostMapping
    public ApiResponse<AuthorSummaryDTO> createAuthor(@RequestBody CreateAuthorRequest createAuthorRequest){
        AuthorSummaryDTO authorDTOSaved = authorService.storeAuthor(createAuthorRequest);
        return ApiResponse.<AuthorSummaryDTO>builder()
                .message("success")
                .data(authorDTOSaved)
                .build();
    }
}
