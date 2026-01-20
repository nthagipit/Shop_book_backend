package com.gipit.bookshop_backend.mapper;

import com.gipit.bookshop_backend.dto.ProccedCheckout.ProccedCheckoutDTO;
import com.gipit.bookshop_backend.models.ProccedCheckOut;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ProccedCheckoutMapper {

    @Autowired
    private ModelMapper modelMapper;

    public ProccedCheckoutDTO toProccedCheckoutDTO(ProccedCheckOut proccedCheckOut) {
        return modelMapper.map(proccedCheckOut, ProccedCheckoutDTO.class);
    }
}
