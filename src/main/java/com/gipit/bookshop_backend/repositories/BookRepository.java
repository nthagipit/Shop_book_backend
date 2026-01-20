package com.gipit.bookshop_backend.repositories;

import com.gipit.bookshop_backend.models.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Integer> {

    @Query("select b from Book b where b.author.authorID = :authorID and b.bookID <> :currentBookID")
    List<Book> findBooksBySameAuthor(@Param("authorID") int authorID,@Param("currentBookID") int currentBookID);

    @Query("select b from Book b join b.listCategories c where c.categoryId in :categories and b.bookID <> :currentBookID")
    List<Book> findBooksByCategories(@Param("categories") List<Integer> categories,@Param("currentBookID") int currentBookID);

    Page<Book> findByBookNameContainingIgnoreCase(@Param("bookName") String bookName, Pageable pageable);
    Page<Book> findByBookNameContainingIgnoreCaseAndListCategories(@Param("bookName") String bookName,List<Integer> categories, Pageable pageable);

    @Query(
            value = """
            select distinct b
            from Book b
            join b.listCategories c
            where c.categoryId in :categories
            """,
            countQuery = """
            select count(distinct b)
            from Book b
            join b.listCategories c
            where c.categoryId in :categories
            """
    )
    Page<Book> findByListCategories(@Param("categories") List<Integer> categories, Pageable pageable);

}
