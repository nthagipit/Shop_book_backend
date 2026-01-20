package com.gipit.bookshop_backend.services;

import com.gipit.bookshop_backend.dto.ProccedCheckout.ProccedCheckoutDTO;
import com.gipit.bookshop_backend.models.ProccedCheckOut;

import java.util.List;

public interface IProccedCheckoutService {
    ProccedCheckOut getProccedCheckOutById(int id);
    List<ProccedCheckoutDTO> getAllProccedCheckOuts();
}
