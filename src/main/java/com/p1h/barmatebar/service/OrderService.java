package com.p1h.barmatebar.service;

import com.p1h.barmate.OrderReady;
import com.p1h.barmatebar.dto.OrderCreateRequest;
import com.p1h.barmatebar.event.OrderEventProducer;
import com.p1h.barmatebar.dto.OrderReadyDto;
import com.p1h.barmatebar.model.OrderStatus;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderEventProducer eventProducer;

    public OrderReadyDto process(OrderCreateRequest orderCreateRequest) {
        var orderReady = OrderReady.newBuilder()
                .setOrderId(orderCreateRequest.getOrderId())
                .setSeatId(orderCreateRequest.getSeatId())
                .setOrderStatus(OrderStatus.READY.toString())
                .build();

        eventProducer.sendOrderReadyEvent(orderReady);

        var orderReadyDto = OrderReadyDto.builder()
                .orderId(orderCreateRequest.getOrderId())
                .seatId(orderCreateRequest.getSeatId())
                .orderStatus(OrderStatus.READY)
                .build();
        return orderReadyDto;
    }

}
