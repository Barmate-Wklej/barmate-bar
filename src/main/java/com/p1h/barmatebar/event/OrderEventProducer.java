package com.p1h.barmatebar.event;

import com.p1h.barmate.OrderReady;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderEventProducer {
    private final KafkaTemplate<String, OrderReady> kafkaTemplate;
    @Value("${spring.kafka.producer.topic}")
    private String TOPIC;

    public void sendOrderReadyEvent(OrderReady orderReady) {
        try {
            var record = new ProducerRecord<>(TOPIC, orderReady.getOrderId(), orderReady);
            kafkaTemplate.send(record);
            log.info("Sent order READY to Kafka: " + orderReady);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send Kafka message", e);
        }
    }
}
