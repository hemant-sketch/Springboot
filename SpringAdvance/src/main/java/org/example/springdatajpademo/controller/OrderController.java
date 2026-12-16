package org.example.springdatajpademo.controller;


import lombok.AllArgsConstructor;
import org.example.springdatajpademo.dto.CreateOrderDto;
import org.example.springdatajpademo.dto.OrderDto;
import org.example.springdatajpademo.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;

    // User -> create
    @PostMapping()
    public ResponseEntity<OrderDto> createOrder(@RequestBody CreateOrderDto createOrderDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(createOrderDto));
    }

    // User -> myOrders
    @GetMapping("/my")
    public ResponseEntity<List<OrderDto>> getMyOrders() {
        return ResponseEntity.status(HttpStatus.OK).body(orderService.getMyOrders());
    }

    // User -> mySpecificOrder
    @GetMapping("/my/{id}")
    public ResponseEntity<OrderDto> getMyOrder(@PathVariable Long orderId) {
        return ResponseEntity.ok(orderService.getMyOrder(orderId));
    }

    // Admin -> all order
    @GetMapping
    public ResponseEntity<List<OrderDto>> getAllOrders() { return  ResponseEntity.ok(orderService.getAllOrders());}

    // Admin -> orders by user
    @GetMapping("/user/{id}")
    public ResponseEntity<List<OrderDto>> getOrderByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.getMyOrdersByUser(userId));
    }

    // Admin -> delete
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrder(@PathVariable Long orderId) {
        orderService.deleteOrder(orderId);
        return ResponseEntity.noContent().build();
    }
}
