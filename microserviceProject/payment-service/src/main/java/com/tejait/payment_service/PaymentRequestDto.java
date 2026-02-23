package com.tejait.payment_service;

import lombok.Data;

@Data
public class PaymentRequestDto {

    private long orderId;
    private int amount;

}
