package com.gipit.bookshop_backend.services.impl;

import com.gipit.bookshop_backend.dto.response.PaymentResponse;
import com.gipit.bookshop_backend.models.Order;
import com.gipit.bookshop_backend.services.IPaymentStrategy;
import com.gipit.bookshop_backend.utils.StatusOrder;
import org.springframework.stereotype.Service;

@Service
public class CodPaymentStrategy implements IPaymentStrategy {
    @Override
    public PaymentResponse processPayment(Order order) {
        order.setStatusOrder(StatusOrder.PENDING);
        return PaymentResponse.builder()
                .paymentType("COD")
                .build();
    }

    @Override
    public int getProccedCheckoutID() {
        return 1;
    }
}
