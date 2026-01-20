package com.gipit.bookshop_backend.dto.request;

import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RecommendationRequest {
    private int authorID;
    private int bookID;
    private List<Integer> categories;
}
