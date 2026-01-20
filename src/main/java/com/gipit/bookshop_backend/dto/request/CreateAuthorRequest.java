package com.gipit.bookshop_backend.dto.request;

import lombok.*;

import java.sql.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateAuthorRequest {
    private String authorName;
    private String gender;
    private Date dateOfBirth;
}
