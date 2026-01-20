package com.gipit.bookshop_backend.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.gipit.bookshop_backend.dto.Image.ImageDTO;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateBookRequest {
    @NotBlank(message = "Book name must be not blank")
    private String bookName;
    @NotBlank(message = "Description must be not blank")
    private String description;
    @NotBlank(message = "ISBN must be not blank")
    @Size(min = 17, max = 17, message = "ISBN must be 17 characters")
    @JsonProperty("ISBN")
    private String ISBN;
    @NotNull
    @Positive(message = "Sell price must be greater than 0")
    private BigDecimal sellPrice;
    @NotNull
    @Positive(message = "Listed price must be greater than 0")
    private BigDecimal listedPrice;
    @NotNull(message = "Quantity is not empty")
    @Min(value = 1, message = "Quantity must be greater than 0")
    private Integer quantity;
    @NotNull(message = "Author is not empty")
    private Integer  authorID;
    @NotNull
    @DecimalMin("1.0")
    @DecimalMax("5.0")
    private Double rank;
    @NotEmpty(message = "Categories mustn't be empty")
    private List<Integer> categories;
    @NotNull
    @Size(min = 1, max = 6, message = "Image must be between 1 to 6")
    private List<MultipartFile> images;
}
