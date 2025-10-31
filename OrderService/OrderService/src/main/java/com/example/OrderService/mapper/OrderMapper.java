package com.example.OrderService.mapper;

import com.example.OrderService.dto.CreateOrderResponseDto;
import com.example.OrderService.dto.OrderRequestDto;
import com.example.OrderService.entity.Order;
import com.example.OrderService.enums.OrderStatus;

public class OrderMapper {

    public static Order toEntity(OrderRequestDto dto) {
        return Order.builder()
                    .userId(dto.getUserId())
                    .status(OrderStatus.PENDING)
                    .build();
    }

    public static CreateOrderResponseDto toCreateOrderResponseDto(Order order) {
        return CreateOrderResponseDto.builder()
                .orderId(order.getId())
                .status(order.getStatus())
                .build();
    }
}
