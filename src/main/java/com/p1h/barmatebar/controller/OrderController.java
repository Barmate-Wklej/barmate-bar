package com.p1h.barmatebar.controller;

import com.p1h.barmatebar.dto.OrderCreateRequest;
import com.p1h.barmatebar.dto.OrderReadyDto;
import com.p1h.barmatebar.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/bar/order")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderReadyDto> processOrder(@RequestBody OrderCreateRequest orderCreateRequest) {
        var orderReadyDto = orderService.process(orderCreateRequest);
        return ResponseEntity.ok(orderReadyDto);
    }
}
