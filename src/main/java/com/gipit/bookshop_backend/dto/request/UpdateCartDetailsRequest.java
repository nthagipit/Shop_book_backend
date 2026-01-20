package com.gipit.bookshop_backend.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Null;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UpdateCartDetailsRequest {
    @NotNull(message = "Sản phẩm không tồn tại")
    private Integer cartDetailsID;
    @NotNull(message = "Quantity is not empty")
    @Min(value = 1, message = "Quantity must be greater than 1")
    private Integer quantity;
    private Boolean checked;
}
