package com.technova.eshop.dto;

import java.math.BigDecimal;

public class RevenueResponse {
    
    private BigDecimal totalRevenue;
    private Long totalOrders;

    public RevenueResponse() {}

    public RevenueResponse(BigDecimal totalRevenue, Long totalOrders) {
        this.totalRevenue = totalRevenue;
        this.totalOrders = totalOrders;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public void setTotalRevenue(BigDecimal totalRevenue) {
        this.totalRevenue = totalRevenue;
    }

    public Long getTotalOrders() {
        return totalOrders;
    }

    public void setTotalOrders(Long totalOrders) {
        this.totalOrders = totalOrders;
    }
}
