package com.gipit.bookshop_backend.services.impl;

import com.gipit.bookshop_backend.dto.ProccedCheckout.ProccedCheckoutDTO;
import com.gipit.bookshop_backend.exception.AppException;
import com.gipit.bookshop_backend.exception.ErrorCode;
import com.gipit.bookshop_backend.mapper.ProccedCheckoutMapper;
import com.gipit.bookshop_backend.models.ProccedCheckOut;
import com.gipit.bookshop_backend.repositories.ProccedCheckoutRepository;
import com.gipit.bookshop_backend.services.IProccedCheckoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProccedCheckoutService implements IProccedCheckoutService {

    @Autowired
    private ProccedCheckoutRepository proccedCheckoutRepository;

    @Autowired
    private ProccedCheckoutMapper proccedCheckoutMapper;

    @Override
    public ProccedCheckOut getProccedCheckOutById(int id) {
        return proccedCheckoutRepository.findByProccedCheckOutID(id)
                .orElseThrow(()->new AppException(ErrorCode.PROCCED_CHECKOUT_NOT_FOUND));
    }

    @Override
    public List<ProccedCheckoutDTO> getAllProccedCheckOuts() {
        List<ProccedCheckOut> list = proccedCheckoutRepository.findAll();
        if (list.isEmpty()) {
            throw new AppException(ErrorCode.PROCCED_CHECKOUT_NOT_FOUND);
        }

        return list.stream().map((item) -> proccedCheckoutMapper.toProccedCheckoutDTO(item)).toList();
    }
}
