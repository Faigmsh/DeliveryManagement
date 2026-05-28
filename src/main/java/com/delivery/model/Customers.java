package com.delivery.model;

public class Customers {
    private int customerId;
    private int customerAccountNumber;
    private String customerName;
    private String customerContact;
    public Customers(){}

    public Customers(int customerId, int customerAccountNumber, String customerName, String customerContact) {
        this.customerId = customerId;
        this.customerAccountNumber = customerAccountNumber;
        this.customerName = customerName;
        this.customerContact = customerContact;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public int getCustomerAccountNumber() {
        return customerAccountNumber;
    }

    public void setCustomerAccountNumber(int customerAccountNumber) {
        this.customerAccountNumber = customerAccountNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerContact() {
        return customerContact;
    }

    public void setCustomerContact(String customerContact) {
        this.customerContact = customerContact;
    }

    @Override
    public String toString() {
        return "Customers{" +
                "customerId=" + customerId +
                ", customerAccountNumber='" + customerAccountNumber + '\'' +
                ", customerName='" + customerName + '\'' +
                ", customerContact='" + customerContact + '\'' +
                '}';
    }
}
