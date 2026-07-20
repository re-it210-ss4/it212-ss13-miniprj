package com.technova.eshop.dto;

import java.math.BigDecimal;

public class OrderItemResponse {
    
    private Long id;
    private Long productId;
    private String productName;
    private Integer quantity;
    private BigDecimal price;

    public OrderItemResponse() {}

    public OrderItemResponse(Long id, Long productId, String productName, Integer quantity, BigDecimal price) {
        this.id = id;
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public static OrderItemResponseBuilder builder() {
        return new OrderItemResponseBuilder();
    }

    public static class OrderItemResponseBuilder {
        private Long id;
        private Long productId;
        private String productName;
        private Integer quantity;
        private BigDecimal price;

        public OrderItemResponseBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public OrderItemResponseBuilder productId(Long productId) {
            this.productId = productId;
            return this;
        }

        public OrderItemResponseBuilder productName(String productName) {
            this.productName = productName;
            return this;
        }

        public OrderItemResponseBuilder quantity(Integer quantity) {
            this.quantity = quantity;
            return this;
        }

        public OrderItemResponseBuilder price(BigDecimal price) {
            this.price = price;
            return this;
        }

        public OrderItemResponse build() {
            return new OrderItemResponse(id, productId, productName, quantity, price);
        }
    }
}
