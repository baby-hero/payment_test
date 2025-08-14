package com.paymentsystem.services;

import com.paymentsystem.models.CustomerModel;

public class CustomerService {
    private CustomerModel customer;

    public CustomerService(CustomerModel customer) {
        this.customer = customer;
    }

    public CustomerModel getCustomer() {
        return this.customer;
    }
    public long getBalance() {
        return this.customer.getBalance();
    }

    public String cashIn(long amount) {
        if (amount <= 0) {
            return "Invalid amount. Please enter a positive value.";
        }

        this.customer.addBalance(amount);
        return "Your available balance:" + this.customer.getBalance();
    }

}

