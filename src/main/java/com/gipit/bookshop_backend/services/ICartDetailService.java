package com.gipit.bookshop_backend.services;

import com.gipit.bookshop_backend.dto.Cart.CartDetailsDTO;
import com.gipit.bookshop_backend.dto.request.UpdateCartDetailsRequest;
import com.gipit.bookshop_backend.dto.request.CreateCartDetailsRequest;

public interface ICartDetailService {
    CartDetailsDTO updateCartDetail(UpdateCartDetailsRequest cartDetailsRequest);
    CartDetailsDTO addCartDetail(int userID,CreateCartDetailsRequest createCartDetailsRequest);
    boolean deleteCartDetail(int cartDetailsId);
}
