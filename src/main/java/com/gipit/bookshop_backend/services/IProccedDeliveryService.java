package com.gipit.bookshop_backend.services;

import com.gipit.bookshop_backend.dto.ProccedDelivery.ProccedDeliveryDTO;
import com.gipit.bookshop_backend.models.ProccedDelivery;

import java.util.List;

public interface IProccedDeliveryService {
    ProccedDelivery getProccedDeliveryById(int id);
    List<ProccedDeliveryDTO> getAllProccedDelivery();
}
