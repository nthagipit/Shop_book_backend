package com.gipit.bookshop_backend.controller;

import com.gipit.bookshop_backend.dto.ProccedDelivery.ProccedDeliveryDTO;
import com.gipit.bookshop_backend.dto.response.ApiResponse;
import com.gipit.bookshop_backend.models.ProccedDelivery;
import com.gipit.bookshop_backend.services.IProccedDeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/procced-delivery")
@CrossOrigin(origins = "http://localhost:3000", allowedHeaders = "*")
public class ProccedDeliveryController {

    @Autowired
    private IProccedDeliveryService proccedDeliveryService;

    @GetMapping()
    public ApiResponse<List<ProccedDeliveryDTO>> getAllProccedDelivery() {
        List<ProccedDeliveryDTO> proccedDelivery = proccedDeliveryService.getAllProccedDelivery();

        return ApiResponse.<List<ProccedDeliveryDTO>>builder()
                .message("Success")
                .data(proccedDelivery)
                .build();
    }
}
