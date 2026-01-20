package com.gipit.bookshop_backend.dto.ProccedDelivery;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProccedDeliveryDTO {
    private int proccedDeliveryID;
    private String proccedDeliveryName;
    private String description;
    private double deliveryFee;
}
