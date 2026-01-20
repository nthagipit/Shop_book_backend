package com.gipit.bookshop_backend.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderRequest {
    @NotBlank(message = "Purchase address is not empty")
    private String purchaseAddress;
    @NotBlank(message = "Delivery address is not empty")
    private String deliveryAddress;
    @NotBlank(message = "Phone number is not empty")
    @Size(min = 10, max = 11, message = "Phone number is invalid")
    private String phoneNumber;
    @NotNull(message = "PROCCED_DELIVERY_NOT_FOUND")
    private Integer proccedDelivery;
    @NotNull(message = "PROCCED_CHECKOUT_NOT_FOUND")
    private Integer proccedCheckout;

}
