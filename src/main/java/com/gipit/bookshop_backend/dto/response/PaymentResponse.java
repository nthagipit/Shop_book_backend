package com.gipit.bookshop_backend.dto.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class PaymentResponse {
    private String paymentType;
    private String clientSecret;
    private String redirectUrl;
}
