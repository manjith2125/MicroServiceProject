package com.tejait.order_service;

import lombok.Data;

@Data
public class OrderRequestDto {
    private int amount;
    private int productId;
    private int qty;
}
