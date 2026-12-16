
package org.example.springdatajpademo.service;

import lombok.AllArgsConstructor;
import org.example.springdatajpademo.dto.CreateOrderDto;
import org.example.springdatajpademo.dto.OrderDto;
import org.example.springdatajpademo.dto.UserDto;
import org.example.springdatajpademo.entities.Order;
import org.example.springdatajpademo.entities.Product;
import org.example.springdatajpademo.entities.User;
import org.example.springdatajpademo.repository.OrderRepository;
import org.example.springdatajpademo.repository.ProductRepository;
import org.example.springdatajpademo.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Objects;

@Service
@AllArgsConstructor
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    private User getLoggedInUser() {
        String email = Objects.requireNonNull(
                SecurityContextHolder.getContext().getAuthentication()
        ).getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }

    private OrderDto map(Order order) {
        User user = order.getUser();

        return new OrderDto(
                order.getId(),
                order.getProduct().getName(),
                order.getPriceAtPurchase(),
                new UserDto(user.getId(), user.getName(), user.getEmail())
        );
    }

    // Create an order for the logged-in user
    public OrderDto createOrder(CreateOrderDto createOrderDto) {
        User user = getLoggedInUser();

        Product product = productRepository.findByIdAndActiveTrue(
                createOrderDto.getProductId()
        ).orElseThrow(() -> new RuntimeException("Product not found"));

        Order order = new Order();
        order.setUser(user);
        order.setProduct(product);
        order.setPriceAtPurchase(product.getPrice());

        Order savedOrder = orderRepository.save(order);

        return map(savedOrder);
    }

    // Get all orders belonging to the logged-in user
    public List<OrderDto> getMyOrders() {
        User user = getLoggedInUser();

        return orderRepository.findByUserId(user.getId())
                .stream()
                .map(this::map)
                .toList();
    }

    // Get one order belonging to the logged-in user
    public OrderDto getMyOrder(Long orderId) {
        User user = getLoggedInUser();

        Order order = orderRepository.findByIdAndUserId(orderId, user.getId())
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return map(order);
    }

    // Admin: get all orders
    public List<OrderDto> getAllOrders() {
        return orderRepository.findAll()
                .stream()
                .map(this::map)
                .toList();
    }

    // Admin: get orders belonging to a particular user
    public List<OrderDto> getMyOrdersByUser(Long userId) {
        return orderRepository.findByUserId(userId)
                .stream()
                .map(this::map)
                .toList();
    }

    // Admin: delete an order
    public void deleteOrder(Long orderId) {
        Order order = orderRepository.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        orderRepository.delete(order);
    }
}
