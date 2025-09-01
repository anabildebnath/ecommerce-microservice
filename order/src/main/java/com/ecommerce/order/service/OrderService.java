package com.ecommerce.order.service;

import org.springframework.stereotype.Service;

import com.ecommerce.order.dto.OrderDto;

@Service
public interface OrderService {
    
    public void placeOrder(OrderDto orderDto);
}
