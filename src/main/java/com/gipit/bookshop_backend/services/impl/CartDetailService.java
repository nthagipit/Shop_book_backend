package com.gipit.bookshop_backend.services.impl;

import com.gipit.bookshop_backend.dto.Cart.CartDetailsDTO;
import com.gipit.bookshop_backend.dto.request.UpdateCartDetailsRequest;
import com.gipit.bookshop_backend.dto.request.CreateCartDetailsRequest;
import com.gipit.bookshop_backend.exception.AppException;
import com.gipit.bookshop_backend.exception.ErrorCode;
import com.gipit.bookshop_backend.mapper.CartDetailsMapper;
import com.gipit.bookshop_backend.models.Book;
import com.gipit.bookshop_backend.models.Cart;
import com.gipit.bookshop_backend.models.CartDetails;
import com.gipit.bookshop_backend.repositories.CartDetailsRepository;
import com.gipit.bookshop_backend.services.IBookService;
import com.gipit.bookshop_backend.services.ICartDetailService;

import com.gipit.bookshop_backend.services.ICartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class CartDetailService implements ICartDetailService {

    @Autowired
    private CartDetailsRepository cartDetailsRepository;

    @Autowired
    private CartDetailsMapper cartDetailsMapper;

    @Autowired
    private IBookService bookService;

    @Autowired
    private ICartService cartService;

    @Transactional
    @Override
    public CartDetailsDTO updateCartDetail(UpdateCartDetailsRequest cartDetailsRequest) {
        CartDetails cartDetail= cartDetailsRepository.findByCartDetailsID(cartDetailsRequest.getCartDetailsID());
        if(cartDetail==null){
            throw new AppException(ErrorCode.BOOK_NOT_FOUND);
        }
        cartDetail.setQuantity(cartDetailsRequest.getQuantity());
        if(cartDetailsRequest.getChecked() != null){
            cartDetail.setChecked(cartDetailsRequest.getChecked());
        }
        CartDetails updatedCartDetail = cartDetailsRepository.save(cartDetail);

        return cartDetailsMapper.toCartDetailsDTO(updatedCartDetail);
    }

    @Transactional
    @Override
    public CartDetailsDTO addCartDetail(int userID,CreateCartDetailsRequest createCartDetailsRequest) {
        Cart cart= cartService.getCartByID(userID);
        Book book=bookService.getBook(createCartDetailsRequest.getBookID());

            for (CartDetails cartDetail : cart.getListCartDetails()){
                if(cartDetail.getBook().getBookID()==(book.getBookID())){
                    cartDetail.setQuantity(cartDetail.getQuantity()+1);
                    return cartDetailsMapper.toCartDetailsDTO(cartDetailsRepository.save(cartDetail) );
                }
            }

            CartDetails cartDetail = CartDetails.builder()
                    .cart(cart)
                    .book(book)
                    .quantity(1)
                    .checked(false)
                    .sellPrice(book.getSellPrice())
                    .build();
         cartDetail =cartDetailsRepository.saveAndFlush(cartDetail);
         cart.getListCartDetails().add(cartDetail);

            return cartDetailsMapper.toCartDetailsDTO(cartDetail);
    }

    @Override
    @Transactional
    public boolean deleteCartDetail(int cartDetailsId) {
        if(cartDetailsRepository.existsById(cartDetailsId)){
            cartDetailsRepository.deleteById(cartDetailsId);
            return true;
        }
        return false;
    }
}
