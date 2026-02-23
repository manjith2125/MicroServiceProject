package com.tejait.order_service;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentRequestDto {

    private long orderId;
    private int amount;
}
