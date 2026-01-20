package com.gipit.bookshop_backend.services.impl;

import com.gipit.bookshop_backend.dto.ProccedDelivery.ProccedDeliveryDTO;
import com.gipit.bookshop_backend.exception.AppException;
import com.gipit.bookshop_backend.exception.ErrorCode;
import com.gipit.bookshop_backend.mapper.ProccedDeliveryMapper;
import com.gipit.bookshop_backend.models.ProccedDelivery;
import com.gipit.bookshop_backend.repositories.ProccedDeliveryRepository;
import com.gipit.bookshop_backend.services.IProccedDeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProccedDeliveryService implements IProccedDeliveryService {
    @Autowired
    private ProccedDeliveryRepository proccedDeliveryRepository;

    @Autowired
    private ProccedDeliveryMapper proccedDeliveryMapper;

    @Override
    public ProccedDelivery getProccedDeliveryById(int id) {
        return proccedDeliveryRepository.findById(id).orElseThrow(()-> new AppException(ErrorCode.PROCCED_DELIVERY_NOT_FOUND));
    }

    @Override
    public List<ProccedDeliveryDTO> getAllProccedDelivery() {
        List<ProccedDelivery> list = proccedDeliveryRepository.findAll();
        if (list.isEmpty()) {
            throw new AppException(ErrorCode.PROCCED_DELIVERY_NOT_FOUND);
        }
        List<ProccedDeliveryDTO> response = list.stream().map((item) -> proccedDeliveryMapper.toProccedDeliveryDTO(item)).toList();

        return response;
    }
}
