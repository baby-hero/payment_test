package com.paymentsystem;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.paymentsystem.models.CustomerModel;
import com.paymentsystem.services.CustomerService;

public class CustomerServiceTest {
   private CustomerService customerService;
   
   @BeforeEach
   public void setUp() {
        CustomerModel customer = new CustomerModel(1, "test", 100000l, new ArrayList<>());
        this.customerService = new CustomerService(customer);
   }

   @Test
   public void testCashInSuccess() {
       this.customerService.cashIn(1000l);
       assert this.customerService.getBalance() == 101000l;
   }
    @Test
   public void testCashInFail() {
       this.customerService.cashIn(-1000l);
       assert this.customerService.getBalance() == 100000l;
   }
}
