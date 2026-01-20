package com.gipit.bookshop_backend.controller;

import com.gipit.bookshop_backend.dto.Cart.CartDTO;
import com.gipit.bookshop_backend.dto.Cart.CartDetailsDTO;
import com.gipit.bookshop_backend.dto.request.CreateCartDetailsRequest;
import com.gipit.bookshop_backend.dto.request.UpdateCartDetailsRequest;
import com.gipit.bookshop_backend.dto.response.ApiResponse;
import com.gipit.bookshop_backend.exception.AppException;
import com.gipit.bookshop_backend.exception.ErrorCode;
import com.gipit.bookshop_backend.mapper.CartDetailsMapper;
import com.gipit.bookshop_backend.models.Cart;
import com.gipit.bookshop_backend.models.UserPrincipal;
import com.gipit.bookshop_backend.services.ICartDetailService;
import com.gipit.bookshop_backend.services.ICartService;
import com.gipit.bookshop_backend.services.impl.CartService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/carts")
@CrossOrigin(origins = "http://localhost:3000")
public class CartController {
    @Autowired
    private ICartService cartService;

    @Autowired
    private ICartDetailService cartDetailService;


    @GetMapping
    public ApiResponse<CartDTO> getCarts(@AuthenticationPrincipal UserPrincipal userPricipal) {
        return ApiResponse.<CartDTO>builder()
                .message("Success")
                .data(cartService.getCarts(userPricipal.getUser().getUserID()))
                .build();
    }

    @GetMapping("/checked")
    public ApiResponse<CartDTO> getCartsChecked(@AuthenticationPrincipal UserPrincipal user) {
        return ApiResponse.<CartDTO>builder()
                .message("Success")
                .data(cartService.getCartChecked(user.getUser().getUserID()))
                .build();
    }

    @PostMapping
    public ApiResponse<CartDTO> addToCart(@AuthenticationPrincipal UserPrincipal userPrincipal, @Valid @RequestBody CreateCartDetailsRequest request) {
        CartDetailsDTO rs= cartDetailService.addCartDetail(userPrincipal.getUser().getUserID(),request);
        if(rs==null){
            throw new AppException(ErrorCode.ERROR_ADD_CART);
        }

        return ApiResponse.<CartDTO>builder()
                .message("Success")
                .data(cartService.getCarts(userPrincipal.getUser().getUserID()))
                .build();
    }

    @PutMapping("/check-all")
    public ApiResponse<CartDTO> updateCheckAll(@RequestParam boolean checked,@AuthenticationPrincipal UserPrincipal userPrincipal
                                               ) {
        return ApiResponse.<CartDTO>builder()
                .message("Success")
                .data(cartService.updateCheckAllCart(userPrincipal.getUser().getUserID(), checked))
                .build();
    }

}
