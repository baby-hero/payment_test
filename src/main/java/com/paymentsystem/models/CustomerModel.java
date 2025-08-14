package com.paymentsystem.models;

public class CustomerModel {
    private long id;
    private String name;
    private long balance;

    public CustomerModel() {
        this.balance = 0;
    }
    
    public CustomerModel(long id, String name, long balance) {
        this.id = id;
        this.name = name;
        this.balance = balance;
    }

    public long getId() {
        return this.id;
    }
    public String getName() {
        return this.name;
    }
    public long getBalance() {
        return this.balance;
    }

    public void addBalance(long amount) {
        this.balance += amount;
    }
}
