package com.example.OrderService.mapper;

import com.example.OrderService.dto.OrderItemDto;
import com.example.OrderService.entity.Order;
import com.example.OrderService.entity.OrderItem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


public class OrderItemMapper {

    public static OrderItem toEntity(OrderItemDto orderItemDto , Order order , double pricePerProd , double totalPrice) {
        return OrderItem.builder()
                .productId(orderItemDto.getProductId())
                .quantity(orderItemDto.getQuantity())
                .pricePerUnit(pricePerProd)
                .totalPrice(totalPrice)
                .order(order)
                .build();

    }
}
