package com.springboot.learning.kit.service;

import com.springboot.learning.kit.domain.Order;
import com.springboot.learning.kit.domain.OrderItem;
import com.springboot.learning.kit.dto.response.OrderStatusResponse;
import com.springboot.learning.kit.exception.OrderNotFoundException;
import com.springboot.learning.kit.repository.OrderItemRepository;
import com.springboot.learning.kit.repository.OrderRepository;
import com.springboot.learning.kit.transformer.OrderTransformer;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderStatusService {

    private final OrderRepository orderRepository;
    private final OrderItemRepository orderItemRepository;
    private final OrderTransformer orderTransformer;

    public void saveOrderStatus() {

    }

    public OrderStatusResponse getOrderStatus(Long uuid) {
        Order order = orderRepository.findById(uuid)
                .orElseThrow(() -> new OrderNotFoundException("Order not found with UUID: " + uuid));
        List<OrderItem> orderItems = orderItemRepository.findByOrderId(uuid);

        if (orderItems.isEmpty()) {
            throw new OrderNotFoundException("No order items found for order with UUID: " + uuid);
        }
        return orderTransformer.transformOrderToResponse(order, orderItems);
    }

}
