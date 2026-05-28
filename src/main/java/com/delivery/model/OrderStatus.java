package com.delivery.model;

public class OrderStatus {
    private int id;
    private String orderStatusName;
    /**
     * Boş Constructor (Default Constructor)
     * Heç bir parametr qəbul etmir və içi boşdur.
     * Niyə lazımdır? JDBC ilə verilənlər bazasından məlumatları çəkəndə, Java ilk öncə bu boş obyekti yaradır,
     * sonra isə SQL-dən gələn dataları setX() metodları ilə bura doldurur.
     */
    public OrderStatus(){}
    public OrderStatus(int id,String orderStatusName){
        this.id=id;
        this.orderStatusName=orderStatusName;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getOrderStatusName() {
        return orderStatusName;
    }

    public void setOrderStatusName(String orderStatusName) {
        this.orderStatusName = orderStatusName;
    }

    @Override
    public String toString() {
        return "OrderStatus{" +
                "id=" + id +
                ", orderStatusName='" + orderStatusName + '\'' +
                '}';
    }
}
