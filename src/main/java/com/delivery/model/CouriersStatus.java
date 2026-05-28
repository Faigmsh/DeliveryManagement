package com.delivery.model;

public class CouriersStatus {
private int id;
private String couriersStatusName;
    /**
     * Boş Constructor (Default Constructor)
     * Heç bir parametr qəbul etmir və içi boşdur.
     * Niyə lazımdır? JDBC ilə verilənlər bazasından məlumatları çəkəndə, Java ilk öncə bu boş obyekti yaradır,
     * sonra isə SQL-dən gələn dataları setX() metodları ilə bura doldurur.
     */
    public CouriersStatus(){}
public CouriersStatus(int id,String name){
    this.id=id;
    this.couriersStatusName=name;
}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCouriersStatusName() {
        return couriersStatusName;
    }

    public void setCouriersStatusName(String couriersStatusName) {
        this.couriersStatusName = couriersStatusName;
    }

    @Override
    public String toString() {
        return "CouriersStatus{" +
                "id=" + id +
                ", couriersStatusName='" + couriersStatusName + '\'' +
                '}';
    }
}

