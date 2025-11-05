package com.p1h.barmatebar.dto;

import lombok.Data;

import java.util.List;

@Data
public class OrderCreateRequest {
    private String orderId;
    private Integer seatId;
    private List<String> items;
}
