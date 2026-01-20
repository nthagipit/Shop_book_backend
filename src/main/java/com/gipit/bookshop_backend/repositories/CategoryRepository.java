package com.gipit.bookshop_backend.repositories;

import com.gipit.bookshop_backend.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    boolean existsByCategoryName(String categoryName);
    Optional<Category> findByCategoryId(int categoryId);
    List<Category> findAllByCategoryIdIn(List<Integer> categoryIds);
}
