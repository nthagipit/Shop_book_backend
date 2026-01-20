package com.gipit.bookshop_backend.services;

import com.gipit.bookshop_backend.dto.Author.AuthorDTO;
import com.gipit.bookshop_backend.dto.Author.AuthorSummaryDTO;
import com.gipit.bookshop_backend.dto.request.CreateAuthorRequest;
import com.gipit.bookshop_backend.models.Author;

import java.util.List;

public interface IAuthorService {
    Author getAuthorById(int id);
    List<AuthorSummaryDTO> getAllAuthors();
    AuthorSummaryDTO storeAuthor( CreateAuthorRequest createAuthorRequest);
}
