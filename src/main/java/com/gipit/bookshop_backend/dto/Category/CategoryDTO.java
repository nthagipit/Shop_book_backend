package com.gipit.bookshop_backend.dto.Category;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CategoryDTO {
    private int categoryId;
    private String categoryName;
}
