package org.example.springdatajpademo.service;

import lombok.AllArgsConstructor;
import org.example.springdatajpademo.dto.CreateOrderDto;
import org.example.springdatajpademo.dto.OrderDto;
import org.example.springdatajpademo.entities.Order;
import org.example.springdatajpademo.entities.User;
import org.example.springdatajpademo.exception.UserNotFoundException;
import org.example.springdatajpademo.repository.OrderRepository;
import org.example.springdatajpademo.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderDto createOrder(Long userId, CreateOrderDto createOrderDto) {
//        User user = userRepository.findById(userId).orElseThrow();
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found with id : " + userId));
        Order order = new Order();
        order.setUser(user);
        order.setProductName(createOrderDto.getProductName());

        Order savedOrder =  orderRepository.save(order);
        return new OrderDto(savedOrder.getId(), savedOrder.getProductName(), savedOrder.getUser());
    }

    public List<OrderDto> getOrdersByUserId(Long userId) {
//        User user = userRepository.findById(userId).orElseThrow();
        List<Order> orders = orderRepository.findByUserId(userId);
        List<OrderDto> orderDtos = new ArrayList<>();

        for(Order order : orders) {
            OrderDto orderDto = new OrderDto(order.getId(), order.getProductName(), order.getUser());
            orderDtos.add(orderDto);
        }

        return orderDtos;
    }
}
