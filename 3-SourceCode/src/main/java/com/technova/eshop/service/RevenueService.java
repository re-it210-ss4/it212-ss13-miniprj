package com.technova.eshop.service;

import com.technova.eshop.dto.RevenueResponse;
import com.technova.eshop.entity.Order;
import com.technova.eshop.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class RevenueService {

    private final OrderRepository orderRepository;

    public RevenueService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional(readOnly = true)
    public RevenueResponse getRevenueStatistics() {
        List<Order> orders = orderRepository.findAll();
        
        BigDecimal totalRevenue = orders.stream()
                .map(Order::getTotalPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
                
        long totalOrders = orders.size();

        return new RevenueResponse(totalRevenue, totalOrders);
    }
}
