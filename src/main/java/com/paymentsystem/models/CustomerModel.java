package com.paymentsystem.models;

import java.util.ArrayList;
import java.util.List;

public class CustomerModel {
    private long id;
    private String name;
    private long balance;
    private final List<BillModel> bills;

    public CustomerModel() {
        this.balance = 0;
        this.bills = new ArrayList<>();
    }
    
    public CustomerModel(long id, String name, long balance, List<BillModel> bills) {
        this.id = id;
        this.name = name;
        this.balance = balance;
        this.bills = bills;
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

    public List<BillModel> getBills() {
        return this.bills;
    }

    public void addBill(BillModel bill) {
        this.bills.add(bill);
    }

    public boolean removeBill(BillModel bill) {
        return this.bills.remove(bill);
    }

    public boolean updateBillByBillId(BillModel updatedBill) {
        if (this.bills == null) {
            return false;
        }
        for (BillModel bill : this.bills) {
            if (bill.getId() == updatedBill.getId()) {
                if (bill.getStatus() != BillStatus.NOT_PAID) {
                    return false;
                }
                bill.setAmount(updatedBill.getAmount());
                bill.setDueDate(updatedBill.getDueDate());
                bill.setProvider(updatedBill.getProvider());
                return true;
            }
        }
        return false;
    }

}
