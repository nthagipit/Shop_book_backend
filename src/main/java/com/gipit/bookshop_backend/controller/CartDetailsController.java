package com.gipit.bookshop_backend.controller;

import com.gipit.bookshop_backend.dto.Cart.CartDetailsDTO;
import com.gipit.bookshop_backend.dto.request.UpdateCartDetailsRequest;
import com.gipit.bookshop_backend.dto.request.CreateCartDetailsRequest;
import com.gipit.bookshop_backend.models.UserPrincipal;
import com.gipit.bookshop_backend.services.ICartDetailService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("${api.prefix}/cart-details")
@CrossOrigin(origins = "http://localhost:3000")
public class CartDetailsController {
    @Autowired
    private ICartDetailService cartDetailService;

    @PatchMapping()
    public CartDetailsDTO updateCartDetails(@Valid @RequestBody UpdateCartDetailsRequest request) {
        return cartDetailService.updateCartDetail(request);
    }
    @PostMapping()
    public CartDetailsDTO addCartDetails(@AuthenticationPrincipal UserPrincipal user,@Valid @RequestBody CreateCartDetailsRequest request) {
        return cartDetailService.addCartDetail(user.getUser().getUserID(), request);
    }
    @DeleteMapping()
    public boolean deleteCartDetails(@RequestParam int cartDetailsID) {
        return cartDetailService.deleteCartDetail(cartDetailsID);
    }
}
