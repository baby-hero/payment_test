package com.paymentsystem.services;

import java.util.List;

import com.paymentsystem.models.BillModel;
import com.paymentsystem.models.BillStatus;
import com.paymentsystem.models.CustomerModel;

public class BillService {
    private CustomerModel customerModel;

    public BillService(CustomerModel customerModel) {
        this.customerModel = customerModel;
    }

    public List<BillModel> getBills() {
        return this.customerModel.getBills();
    }
    public BillModel getBillByBillId(long billId) {
        List<BillModel> bills = this.customerModel.getBills();
        if (bills == null) {
            return null;
        }
        for (BillModel bill : bills) {
            if (bill.getId() == billId) {
                return bill;
            }
        }
        return null;
    }
    public synchronized boolean payBill(long billId) {
        if (billId <= 0) {
            return false;
        }
        BillModel bill = this.getBillByBillId(billId);
        if (bill == null) {
            return false;
        }
        if (!bill.isValidDueDate()) {
            return false;
        }
        if (bill.getStatus() != BillStatus.NOT_PAID) {
            return false;
        }
        if (bill.getAmount() > this.customerModel.getBalance()) {
            return false;
        }
        bill.setStatus(BillStatus.PAID);
        this.customerModel.addBalance(-bill.getAmount());
        return true;
    }
    public boolean addBill(BillModel bill) {
        if (bill == null) {
            return false;
        }

        if (!bill.validateNewBill()) {
            return false;
        }

        this.customerModel.addBill(bill);
        return true;
    }

    public boolean removeBill(long billId) {
        if (billId <= 0) {
            return false;
        }
        BillModel bill = this.getBillByBillId(billId);
        if (bill == null) {
            return false;
        }
        return this.customerModel.removeBill(bill);
    }

    public boolean updateBill(BillModel updatedBill) {
        if (updatedBill == null) {
            return false;
        }
        if (!updatedBill.validateUpdateBill()) {
            return false;
        }
        return this.customerModel.updateBillByBillId(updatedBill);
    }

    public String printListBill() {
        StringBuffer sb = new StringBuffer();
        sb.append(BillModel.getHeader()).append("\n");

        List<BillModel> bills = this.customerModel.getBills();
        if (bills != null) {
            for (BillModel bill : bills) {
                sb.append(bill.toString()).append("\n");
            }
        }

        return sb.toString();
    }

    public String printBillByBillId(long billId) {
        StringBuffer sb = new StringBuffer();
        sb.append(BillModel.getHeader()).append("\n");
        BillModel bill = this.getBillByBillId(billId);
        if (bill != null) {
            sb.append(bill.toString()).append("\n");
        }
        return sb.toString();
    }

}
