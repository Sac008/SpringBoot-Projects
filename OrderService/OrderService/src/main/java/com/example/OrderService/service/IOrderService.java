package com.example.OrderService.service;

import com.example.OrderService.dto.CreateOrderResponseDto;
import com.example.OrderService.dto.OrderRequestDto;

public interface IOrderService {

    CreateOrderResponseDto createOrder(OrderRequestDto requestDto);
}
