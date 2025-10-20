package com.p1h.barmatebar.event;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.p1h.barmatebar.model.OrderReady;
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
    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper = new ObjectMapper();
    @Value("${spring.kafka.producer.topic}")
    private String TOPIC;

    public void sendOrderReadyEvent(OrderReady orderReady) {
        try {
            var payload = objectMapper.writeValueAsString(orderReady);
            var record = new ProducerRecord<>(TOPIC, orderReady.getOrderId(), payload);
            kafkaTemplate.send(record);
            log.info("Sent order READY to Kafka: " + payload);
        } catch (Exception e) {
            throw new RuntimeException("Failed to send Kafka message", e);
        }
    }
}
