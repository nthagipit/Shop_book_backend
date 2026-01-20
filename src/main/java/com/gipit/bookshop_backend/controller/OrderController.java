package com.gipit.bookshop_backend.controller;

import com.gipit.bookshop_backend.dto.Order.OrderDTO;
import com.gipit.bookshop_backend.dto.request.OrderRequest;
import com.gipit.bookshop_backend.dto.response.ApiResponse;
import com.gipit.bookshop_backend.dto.response.CreateOrderResponse;
import com.gipit.bookshop_backend.models.UserPrincipal;
import com.gipit.bookshop_backend.services.IOrderService;
import com.gipit.bookshop_backend.services.impl.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${api.prefix}/orders")
@CrossOrigin(origins = "http://localhost:3000", allowedHeaders = "*")
public class OrderController {
    @Autowired
    private IOrderService orderService;

    @PostMapping()
    public ApiResponse<CreateOrderResponse> createOrder(@AuthenticationPrincipal UserPrincipal userPrincipal, @Valid @RequestBody OrderRequest orderRequest) {
        return ApiResponse.<CreateOrderResponse>builder()
                .message("Successfully created a new order")
                .data(orderService.createOrderFromCart(userPrincipal.getUser().getUserID(), orderRequest))
                .build();
    }
}
