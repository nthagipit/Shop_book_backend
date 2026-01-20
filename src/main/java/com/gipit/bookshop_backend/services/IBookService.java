package com.gipit.bookshop_backend.services;

import com.gipit.bookshop_backend.dto.Book.BookDTO;
import com.gipit.bookshop_backend.dto.Book.BookSummaryDTO;
import com.gipit.bookshop_backend.dto.request.CreateBookRequest;
import com.gipit.bookshop_backend.dto.request.RecommendationRequest;
import com.gipit.bookshop_backend.models.Book;
import org.springframework.data.domain.Page;

import java.util.List;


public interface IBookService {
    Page<BookSummaryDTO> getAllBooks(int page, int size);
    BookDTO createBook(CreateBookRequest createBookRequest);
    BookDTO getBookById(int id);
    Book getBook(int bookID);
    List<BookSummaryDTO> getRecommendBooks(RecommendationRequest recommendationRequest);
    Page<BookSummaryDTO> getBookBySearch(String bookName,List<Integer> categoriesId,int page, int size);
    Page<BookSummaryDTO> getBookByCategories(List<Integer> categoriesId,int page, int size);
}
