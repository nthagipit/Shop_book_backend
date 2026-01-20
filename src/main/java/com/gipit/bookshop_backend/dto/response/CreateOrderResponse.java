package com.gipit.bookshop_backend.dto.response;

import com.gipit.bookshop_backend.dto.Order.OrderDTO;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CreateOrderResponse {
    private OrderDTO order;
    private String paymentType;
    private String clientSecret;
}
