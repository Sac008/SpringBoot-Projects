package com.example.OrderService.service;

import com.example.OrderService.clients.ProductServiceClient;
import com.example.OrderService.dto.CreateOrderResponseDto;
import com.example.OrderService.dto.OrderItemDto;
import com.example.OrderService.dto.OrderRequestDto;
import com.example.OrderService.dto.ProductDto;
import com.example.OrderService.entity.Order;
import com.example.OrderService.entity.OrderItem;
import com.example.OrderService.mapper.OrderItemMapper;
import com.example.OrderService.mapper.OrderMapper;
import com.example.OrderService.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements IOrderService {

    private final OrderRepository orderRepository;
    private final ProductServiceClient productServiceClient;

    public OrderServiceImpl(OrderRepository orderRepository , ProductServiceClient productServiceClient) {
        this.orderRepository = orderRepository;
        this.productServiceClient = productServiceClient;
    }
    @Override
    public CreateOrderResponseDto createOrder(OrderRequestDto requestDto) {
        // Persist the order in orders table
        Order order = OrderMapper.toEntity(requestDto);

        List<OrderItem> items = new ArrayList<>();

        for(OrderItemDto item: requestDto.getItems()) {

            // Fetch the product details for every item
            ProductDto product = productServiceClient.getProductById(item.getProductId());
            double pricePerProuct = product.getPrice();
            double totalPrice = pricePerProuct * item.getQuantity();
            OrderItem orderItem = OrderItemMapper.toEntity(item , order , pricePerProuct , totalPrice);
            items.add(orderItem);
        }
        order.setItems(items);
        Order createdOrder = orderRepository.save(order);
        return OrderMapper.toCreateOrderResponseDto(order);
    }
}
