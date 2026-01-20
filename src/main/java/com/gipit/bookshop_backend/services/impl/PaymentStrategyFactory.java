package com.gipit.bookshop_backend.services.impl;

import com.gipit.bookshop_backend.exception.AppException;
import com.gipit.bookshop_backend.exception.ErrorCode;
import com.gipit.bookshop_backend.services.IPaymentStrategy;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentStrategyFactory {

    private final List<IPaymentStrategy> paymentStrategies;
    public PaymentStrategyFactory(List<IPaymentStrategy> paymentStrategies) {
        this.paymentStrategies = paymentStrategies;
    }

    public IPaymentStrategy getPaymentStrategy(int checkoutId) {
        return paymentStrategies.stream()
                .filter(s->s.getProccedCheckoutID() == checkoutId)
                .findFirst()
                .orElseThrow(()-> new AppException(ErrorCode.INVALID_PAYMENT_METHOD));
    }
}
