package com.gipit.bookshop_backend.services.impl;

import com.gipit.bookshop_backend.dto.Author.AuthorDTO;
import com.gipit.bookshop_backend.dto.Author.AuthorSummaryDTO;
import com.gipit.bookshop_backend.dto.request.CreateAuthorRequest;
import com.gipit.bookshop_backend.exception.AppException;
import com.gipit.bookshop_backend.exception.ErrorCode;
import com.gipit.bookshop_backend.models.Author;
import com.gipit.bookshop_backend.repositories.AuthorRepository;
import com.gipit.bookshop_backend.services.IAuthorService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthorService implements IAuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public Author getAuthorById(int id) {
        return authorRepository.findById(id).orElseThrow(()->new AppException(ErrorCode.AUTHOR_NOT_FOUND));
    }

    @Override
    public List<AuthorSummaryDTO> getAllAuthors() {
        List<Author> authors= authorRepository.findAll();
        List<AuthorSummaryDTO> result= authors.stream().map(x -> modelMapper.map(x, AuthorSummaryDTO.class)).collect(Collectors.toList());
        return result;
    }

    @Override
    public AuthorSummaryDTO storeAuthor(CreateAuthorRequest createAuthorRequest) {
        if(authorRepository.existsByAuthorName(createAuthorRequest.getAuthorName()))
        {
            throw new AppException(ErrorCode.USER_EXISTS);
        }
        Author author = modelMapper.map(createAuthorRequest, Author.class);
        Author authorSaved = authorRepository.save(author);
        return modelMapper.map(authorSaved, AuthorSummaryDTO.class);
    }
}
