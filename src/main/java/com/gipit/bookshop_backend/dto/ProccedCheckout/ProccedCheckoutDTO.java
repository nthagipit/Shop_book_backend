package com.gipit.bookshop_backend.dto.ProccedCheckout;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProccedCheckoutDTO {
    private int proccedCheckOutID;
    private String proccedCheckOutName;
    private String description;
    private double checkOutFee;
    private String code;
}
