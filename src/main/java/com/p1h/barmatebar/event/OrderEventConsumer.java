package com.p1h.barmatebar.event;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.p1h.barmatebar.model.Order;
import com.p1h.barmatebar.model.OrderReady;
import com.p1h.barmatebar.model.OrderStatus;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderEventConsumer {
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final OrderEventProducer eventProducer;

    @KafkaListener(topics = "orders.created", groupId = "orders-group")
    public void consume(String orderCreatedEvent) {
        try {
            log.info("consumed: " + orderCreatedEvent);
            var order = objectMapper.readValue(orderCreatedEvent, Order.class);
            var orderReady = OrderReady.builder()
                    .orderId(order.getOrderId())
                    .seatId(order.getSeatId())
                    .orderStatus(OrderStatus.READY)
                    .build();
            eventProducer.sendOrderReadyEvent(orderReady);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }


    }
}
