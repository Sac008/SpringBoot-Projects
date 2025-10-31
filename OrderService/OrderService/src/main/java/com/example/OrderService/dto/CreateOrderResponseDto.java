package com.example.OrderService.dto;

import com.example.OrderService.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateOrderResponseDto {

    private Long orderId;
    private OrderStatus status;
}
