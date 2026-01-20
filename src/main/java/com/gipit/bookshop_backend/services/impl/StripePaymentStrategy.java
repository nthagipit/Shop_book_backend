package com.gipit.bookshop_backend.services.impl;

import com.gipit.bookshop_backend.dto.response.PaymentResponse;
import com.gipit.bookshop_backend.exception.AppException;
import com.gipit.bookshop_backend.models.Order;
import com.gipit.bookshop_backend.services.IPaymentStrategy;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.stereotype.Service;

@Service
public class StripePaymentStrategy implements IPaymentStrategy {
    @Override
    public PaymentResponse processPayment(Order order) {
        try {
            PaymentIntent intent = PaymentIntent.create(
                    PaymentIntentCreateParams.builder()
                            .setAmount((long)order.getTotalProductPrices())
                            .setCurrency("vnd")
                            .putMetadata("orderId",String.valueOf(order.getOrderID()))
                            .build()
            );

            return PaymentResponse.builder()
                    .paymentType("STRIPE")
                    .clientSecret(intent.getClientSecret())
                    .build();
        }catch (StripeException e){
            throw new RuntimeException(e);
        }
    }

    @Override
    public int getProccedCheckoutID() {
        return 2;
    }
}
