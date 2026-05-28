package com.delivery.model;

import java.math.BigDecimal;

public class Order {
    private int id;
    private Customers customerId;
    private Courier courierId;
    private BigDecimal payAmount;
    private OrderStatus orderStatus;
    public Order(){};

    public Order(int id, Customers customerId, Courier courierId, BigDecimal payAmount, OrderStatus orderStatus) {
        this.id = id;
        this.customerId = customerId;
        this.courierId = courierId;
        this.payAmount = payAmount;
        this.orderStatus = orderStatus;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Customers getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Customers customerId) {
        this.customerId = customerId;
    }

    public Courier getCourierId() {
        return courierId;
    }

    public void setCourierId(Courier courierId) {
        this.courierId = courierId;
    }

    public BigDecimal getPayAmount() {
        return payAmount;
    }

    public void setPayAmount(BigDecimal payAmount) {
        this.payAmount = payAmount;
    }

    public OrderStatus getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(OrderStatus orderStatus) {
        this.orderStatus = orderStatus;
    }

    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", customerId=" + customerId +
                ", courierId=" + courierId +
                ", payAmount=" + payAmount +
                ", orderStatus=" + orderStatus +
                '}';
    }
}
