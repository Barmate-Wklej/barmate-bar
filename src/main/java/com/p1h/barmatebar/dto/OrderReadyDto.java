package com.p1h.barmatebar.dto;

import com.p1h.barmatebar.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderReadyDto {
    private String orderId;
    private Integer seatId;
    @Builder.Default
    private OrderStatus orderStatus = OrderStatus.READY;
}
