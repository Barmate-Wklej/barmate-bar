package com.p1h.barmatebar.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Order {
    @Builder.Default
    private String orderId = UUID.randomUUID().toString();
    private Integer seatId;
    private String userName;
    private List<String> items;
    @Builder.Default
    private OrderStatus orderStatus = OrderStatus.CREATED;
    @Builder.Default
    private String createdAt = LocalDateTime.now().toString();
}
