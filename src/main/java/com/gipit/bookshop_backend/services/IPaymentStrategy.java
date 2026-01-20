package com.gipit.bookshop_backend.services;

import com.gipit.bookshop_backend.dto.response.PaymentResponse;
import com.gipit.bookshop_backend.models.Order;

public interface IPaymentStrategy {
    PaymentResponse processPayment(Order order);
    int getProccedCheckoutID();
}
