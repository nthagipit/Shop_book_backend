package com.gipit.bookshop_backend.controller;

import com.gipit.bookshop_backend.dto.ProccedCheckout.ProccedCheckoutDTO;
import com.gipit.bookshop_backend.dto.response.ApiResponse;
import com.gipit.bookshop_backend.services.IProccedCheckoutService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("${api.prefix}/procced-checkout")
@CrossOrigin(origins = "http://localhost:3000", allowedHeaders = "*")
public class ProccedCheckoutController {

    @Autowired
    private IProccedCheckoutService proccedCheckoutService;

    @GetMapping
    public ApiResponse<List<ProccedCheckoutDTO>> getProccedCheckout() {
        return ApiResponse.<List<ProccedCheckoutDTO>>builder()
                .message("Success")
                .data(proccedCheckoutService.getAllProccedCheckOuts())
                .build();

    }

}
