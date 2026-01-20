package com.gipit.bookshop_backend.mapper;

import com.gipit.bookshop_backend.dto.ProccedDelivery.ProccedDeliveryDTO;
import com.gipit.bookshop_backend.models.ProccedDelivery;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProccedDeliveryMapper {

    @Autowired
    private ModelMapper modelMapper;

    public ProccedDeliveryDTO toProccedDeliveryDTO(ProccedDelivery proccedDelivery) {
        return modelMapper.map(proccedDelivery, ProccedDeliveryDTO.class);
    }
}
