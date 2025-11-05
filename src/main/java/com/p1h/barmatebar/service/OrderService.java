package com.p1h.barmatebar.service;

import com.p1h.barmatebar.dto.OrderCreateRequest;
import com.p1h.barmatebar.event.OrderEventProducer;
import com.p1h.barmatebar.model.OrderReady;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderEventProducer eventProducer;

    public OrderReady process(OrderCreateRequest orderCreateRequest) {
        var orderReady = OrderReady.builder()
                .orderId(orderCreateRequest.getOrderId())
                .seatId(orderCreateRequest.getSeatId())
                .build();
        eventProducer.sendOrderReadyEvent(orderReady);
        return orderReady;
    }

}
