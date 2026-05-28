package com.delivery.model;

public class Courier {
    private int id;
    private int courierNumber;
    private String courierName;
    private CouriersStatus couriersStatus;

    public Courier() {}

    public Courier(int id, int courierNumber, String courierName, CouriersStatus courierStatus) {
        this.id = id;
        this.courierNumber = courierNumber;
        this.courierName = courierName;
        this.couriersStatus = couriersStatus;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCourierNumber() {
        return courierNumber;
    }

    public void setCourierNumber(int couriersNumber) {
        this.courierNumber = couriersNumber;
    }

    public String getCourierName() {
        return courierName;
    }

    public void setCourierName(String couriersName) {
        this.courierName = couriersName;
    }

    public CouriersStatus getCourierStatus() {
        return couriersStatus ;
    }

    public void setCourierStatus(CouriersStatus couriersStatus) {
        this.couriersStatus = couriersStatus;
    }

    @Override
    public String toString() {
        return "Courier{" +
                "id=" + id +
                ", couriersNumber='" + courierNumber + '\'' +
                ", couriersName='" + courierName + '\'' +
                ", couriersStatus=" + couriersStatus +
                '}';
    }
}
