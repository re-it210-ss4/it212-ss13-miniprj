package com.technova.eshop.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;

public class OrderRequest {
    
    @NotBlank(message = "Địa chỉ giao hàng không được để trống")
    private String shippingAddress;

    @NotEmpty(message = "Đơn hàng phải chứa ít nhất một sản phẩm")
    private List<OrderItemRequest> items;

    public OrderRequest() {}

    public OrderRequest(String shippingAddress, List<OrderItemRequest> items) {
        this.shippingAddress = shippingAddress;
        this.items = items;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public List<OrderItemRequest> getItems() {
        return items;
    }

    public void setItems(List<OrderItemRequest> items) {
        this.items = items;
    }
}
