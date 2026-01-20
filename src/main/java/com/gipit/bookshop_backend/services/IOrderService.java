package com.gipit.bookshop_backend.services;

import com.gipit.bookshop_backend.dto.Order.OrderDTO;
import com.gipit.bookshop_backend.dto.request.OrderRequest;
import com.gipit.bookshop_backend.dto.response.CreateOrderResponse;
import com.gipit.bookshop_backend.models.Order;
import com.gipit.bookshop_backend.utils.StatusOrder;

public interface IOrderService {
    CreateOrderResponse createOrderFromCart(int userID, OrderRequest orderRequest);
    Order updateOrder(int orderID, StatusOrder statusOrder);
}
