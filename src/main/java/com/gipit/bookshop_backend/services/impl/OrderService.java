package com.gipit.bookshop_backend.services.impl;

import com.gipit.bookshop_backend.dto.Order.OrderDTO;
import com.gipit.bookshop_backend.dto.request.OrderRequest;
import com.gipit.bookshop_backend.dto.response.CreateOrderResponse;
import com.gipit.bookshop_backend.dto.response.PaymentResponse;
import com.gipit.bookshop_backend.exception.AppException;
import com.gipit.bookshop_backend.exception.ErrorCode;
import com.gipit.bookshop_backend.mapper.OrderMapper;
import com.gipit.bookshop_backend.models.*;
import com.gipit.bookshop_backend.repositories.OrderRepository;
import com.gipit.bookshop_backend.services.*;
import com.gipit.bookshop_backend.utils.StatusOrder;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class OrderService implements IOrderService {
    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private IUserService userService;

    @Autowired
    private ICartService cartService;

    @Autowired
    private ICartDetailService cartDetailService;

    @Autowired
    private IProccedDeliveryService proccedDeliveryService;

    @Autowired
    private IProccedCheckoutService proccedCheckoutService;

    @Autowired
    private OrderMapper orderMapper;

    @Autowired
    private PaymentStrategyFactory paymentStrategyFactory;

    @Override
    @Transactional
    public CreateOrderResponse createOrderFromCart(int userID, OrderRequest orderRequest) {
        User user = userService.getUserById(userID);
        Cart cart=cartService.getCartByID(userID);
        ProccedDelivery proccedDelivery = proccedDeliveryService.getProccedDeliveryById(orderRequest.getProccedDelivery());
        ProccedCheckOut proccedCheckOut =   proccedCheckoutService.getProccedCheckOutById(orderRequest.getProccedCheckout());

        List<CartDetails> checkedItems= cart.getListCartDetails()
                .stream()
                .filter(CartDetails::isChecked)
                .toList();
        if(checkedItems.isEmpty()){
            throw new AppException(ErrorCode.ORDER_NOT_SUCCESS);
        }

        Order order= Order.builder()
                .orderDate(new Date(System.currentTimeMillis()))
                .deliveryDate(new Date(System.currentTimeMillis()))
                .user(user)
                .phoneNumber(orderRequest.getPhoneNumber())
                .deliveryAddress(orderRequest.getDeliveryAddress())
                .purchaseAddress(orderRequest.getPurchaseAddress())
                .proccedDelivery(proccedDelivery)
                .proccedCheckOut(proccedCheckOut)
                .statusOrder(StatusOrder.PENDING)
                .build();

        List<OrderDetails> list= new ArrayList<>();
        double totalProduct=0;

        for(CartDetails  item : checkedItems){
            if(item.getQuantity() > item.getBook().getQuantity()){
                throw new AppException(ErrorCode.OUT_OF_STOCK);
            }
            OrderDetails orderDetails=OrderDetails.builder()
                        .quantity(item.getQuantity())
                        .sellPrice(item.getSellPrice())
                        .book(item.getBook())
                        .order(order)
                        .build();
            list.add(orderDetails);
            totalProduct+=item.getQuantity()*item.getSellPrice();
            cartDetailService.deleteCartDetail(item.getCartDetailsID());
        }
        order.setListOrderDetails(list);
        order.setTotalPrices(totalProduct);
        order.setTotalProductPrices(totalProduct + proccedDelivery.getDeliveryFee());
        order = orderRepository.save(order);

        IPaymentStrategy strategy = paymentStrategyFactory.getPaymentStrategy(proccedCheckOut.getProccedCheckOutID());
        PaymentResponse paymentResponse = strategy.processPayment(order);


        cart.getListCartDetails().removeAll(checkedItems);
        return CreateOrderResponse.builder()
                .order(orderMapper.toOrderDTO(order))
                .paymentType(paymentResponse.getPaymentType())
                .clientSecret(paymentResponse.getClientSecret())
                .build();
    }

    @Transactional
    @Override
    public Order updateOrder(int orderID, StatusOrder statusOrder) {
        Order order = orderRepository.findByOrderID(orderID)
                .orElseThrow(()-> new AppException(ErrorCode.ORDER_NOT_EXISTS));
        order.setStatusOrder(statusOrder);
        order = orderRepository.save(order);

        return order;
    }
}
