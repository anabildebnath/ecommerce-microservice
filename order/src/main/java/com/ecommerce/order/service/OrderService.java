package com.ecommerce.order.service;

import com.ecommerce.order.dto.OrderDto;


public interface OrderService {
    
    public void placeOrder(OrderDto orderDto);
}
