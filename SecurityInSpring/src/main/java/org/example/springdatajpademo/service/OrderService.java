package org.example.springdatajpademo.service;

import lombok.AllArgsConstructor;
import org.example.springdatajpademo.dto.CreateOrderDto;
import org.example.springdatajpademo.dto.OrderDto;
import org.example.springdatajpademo.dto.UserDto;
import org.example.springdatajpademo.entities.Order;
import org.example.springdatajpademo.entities.User;
import org.example.springdatajpademo.exception.UserNotFoundException;
import org.example.springdatajpademo.repository.OrderRepository;
import org.example.springdatajpademo.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    private User getLoggedInUser() {
        String email = Objects.requireNonNull(SecurityContextHolder.getContext()
                        .getAuthentication())
                .getName();

        return userRepository.findByEmail(email).orElseThrow(()-> new UsernameNotFoundException("User not found"));
    }

    private OrderDto map(Order order) {
        User user = order.getUser();
        return new OrderDto(
                order.getId(),
                order.getProductName(),
                new UserDto(user.getId(), user.getName(), user.getEmail())
        );
    }

    public OrderDto createOrder(CreateOrderDto createOrderDto) {
        User user = getLoggedInUser();

        Order order = new Order();
        order.setUser(user);
        order.setProductName(createOrderDto.getProductName());

        Order savedOrder =  orderRepository.save(order);

        return map(savedOrder);
    }

    public List<OrderDto> getMyOrders() {
        User user  = getLoggedInUser();

        return orderRepository.findByUserId(user.getId())
                .stream()
                .map(this::map)
                .toList();
    }

    public OrderDto getMyOrder(Long orderId) {
        User user = getLoggedInUser();

        Order order = orderRepository.findByIdAndUserId(orderId, user.getId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return map(order);
    }

    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    public List<OrderDto> getMyOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::map)
                .toList();
    }

    public void deleteOrder(Long orderId) {
//        Order order = orderRepository.findById(orderId)
//                .orElseThrow(() -> new RuntimeException("Order not found"));
        orderRepository.deleteById(orderId);
    }


}
