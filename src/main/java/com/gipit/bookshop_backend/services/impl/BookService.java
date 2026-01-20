package com.gipit.bookshop_backend.services.impl;

import com.gipit.bookshop_backend.dto.Book.BookDTO;
import com.gipit.bookshop_backend.dto.Book.BookSummaryDTO;
import com.gipit.bookshop_backend.dto.request.CreateBookRequest;
import com.gipit.bookshop_backend.dto.request.RecommendationRequest;
import com.gipit.bookshop_backend.exception.AppException;
import com.gipit.bookshop_backend.exception.ErrorCode;
import com.gipit.bookshop_backend.mapper.BookMapper;
import com.gipit.bookshop_backend.models.Author;
import com.gipit.bookshop_backend.models.Book;
import com.gipit.bookshop_backend.models.Category;
import com.gipit.bookshop_backend.models.Image;
import com.gipit.bookshop_backend.repositories.BookRepository;
import com.gipit.bookshop_backend.services.IBookService;
import com.gipit.bookshop_backend.services.IFileStorageService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.*;
import java.util.stream.Collectors;


@Service
public class BookService implements IBookService {
    private static final String FOLDER = "books";
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorService authorService;

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private IFileStorageService fileStorageService;

    @Autowired
    private BookMapper bookMapper;
    @Override
    public Page<BookSummaryDTO> getAllBooks(int page, int size) {
        Pageable pageable= PageRequest.of(page,size);

        Page<Book> books= bookRepository.findAll(pageable);
        return books.map(book ->bookMapper.toSummary(book));
    }

    @Override
    @Transactional
    @PreAuthorize("hasRole('ADMIN')")
    public BookDTO createBook(CreateBookRequest createBookRequest) {
        Author author=authorService.getAuthorById(createBookRequest.getAuthorID());
        List<Image> images= new ArrayList<>();
        List<Category> categories= categoryService.finAllCategory(createBookRequest.getCategories());
        if(categories.size() != createBookRequest.getCategories().size()){
            throw new AppException(ErrorCode.CATEGORY_NOT_FOUND);
        }
        Book book=Book.builder()
                .author(author)
                .bookName(createBookRequest.getBookName())
                .ISBN(createBookRequest.getISBN())
                .description(createBookRequest.getDescription())
                .sellPrice(createBookRequest.getSellPrice().doubleValue())
                .listedPrice(createBookRequest.getListedPrice().doubleValue())
                .averageRank(createBookRequest.getRank())
                .quantity(createBookRequest.getQuantity())
                .listCategories(categories)
                .build();
        for(MultipartFile image: createBookRequest.getImages()){
            Image imageSaved = Image.builder()
                    .book(book)
                    .link(fileStorageService.saveFile(image, FOLDER))
                    .imageName(UUID.randomUUID().toString())
                    .build();
            images.add(imageSaved);
        }
        book.setListImages(images);
        book=bookRepository.save(book);

        return bookMapper.toDTO(book);
    }

    @Override
//    @PreAuthorize("hasRole('USER')")
    public BookDTO getBookById(int id) {
        Book book=bookRepository.findById(id).orElseThrow(()->new AppException(ErrorCode.BOOK_NOT_FOUND));
        return bookMapper.toDTO(book);
    }

    @Override
    public Book getBook(int bookID) {
        return bookRepository.findById(bookID).orElseThrow(()->new AppException(ErrorCode.BOOK_NOT_FOUND));
    }

    @Override
    public List<BookSummaryDTO> getRecommendBooks(RecommendationRequest recommendationRequest) {
        List<Book> recommendations= new ArrayList<>();
        recommendations.addAll(bookRepository.findBooksBySameAuthor(recommendationRequest.getAuthorID(), recommendationRequest.getBookID()));
        recommendations.addAll(bookRepository.findBooksByCategories(recommendationRequest.getCategories(), recommendationRequest.getBookID()));
        Set<Book> uniqueRecommendations= new HashSet<>(recommendations);
        List<Book> result= uniqueRecommendations.stream().limit(20).collect(Collectors.toList());
        return result.stream().map(book->bookMapper.toSummary(book)).collect(Collectors.toList());
    }

    @Override
    public Page<BookSummaryDTO> getBookBySearch(String bookName,List<Integer> categoriesId,int page, int size) {
        Pageable pageable= PageRequest.of(page,size);
        Page<Book> list;
        if(categoriesId!=null){
            list=bookRepository.findByBookNameContainingIgnoreCaseAndListCategories(bookName,categoriesId,pageable);
        }else{
            list= bookRepository.findByBookNameContainingIgnoreCase(bookName,pageable);
        }
        return list.map(book ->bookMapper.toSummary(book));
    }

    @Override
    public Page<BookSummaryDTO> getBookByCategories(List<Integer> categoriesId, int page, int size) {
        Pageable pageable = PageRequest.of(page,size);
        Page<Book> list;
        if(categoriesId.size() == 0){
            return null;
        }

        list = bookRepository.findByListCategories(categoriesId,pageable);
        return list.map((book)->bookMapper.toSummary(book));
    }

}
