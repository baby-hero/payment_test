package com.paymentsystem;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.paymentsystem.models.BillModel;
import com.paymentsystem.models.BillStatus;
import com.paymentsystem.models.CustomerModel;
import com.paymentsystem.services.BillService;

public class BillServiceTest {
    private BillService billService;

    @BeforeEach
    public void setUp() {
        CustomerModel customer = new CustomerModel(1, "test", 1000000l, new ArrayList<>());
        this.billService = new BillService(customer);
        String addBill = "ADD_BILL INTERNET 100000 30/08/2025 VNPT";
        String[] parts = addBill.split(" ");
        BillModel bill = BillModel.getNewBill(parts);
        this.billService.addBill(bill);
    }

    @Test
    public void testAddBillSuccess() {
        String addBill = "ADD_BILL WATER 200000 30/08/2025 SAVACO";
        String[] parts = addBill.split(" ");
        BillModel bill = BillModel.getNewBill(parts);
        this.billService.addBill(bill);
        assert this.billService.getBills().size() == 2;
    }

    @Test
    public void testRemoveBillSuccess() {
        List<BillModel> bills = this.billService.getBills();
        assert this.billService.getBills().size() == 1;
        BillModel bill = bills.get(0);
        assert this.billService.removeBill(bill.getId());
        assert this.billService.getBills().size() == 0;
    }

    @Test
    public void testUpdateBillSuccess() {
        List<BillModel> bills = this.billService.getBills();
        assert this.billService.getBills().size() == 1;
        String updateBillCommand = "UPDATE_BILL 1 200000 15/09/2025 VIETTEL";
        String[] parts = updateBillCommand.split(" ");
        BillModel updateBill = BillModel.getUpdateBill(parts);
        BillModel bill = bills.get(0);
        updateBill.setId(bill.getId());
        assert this.billService.updateBill(updateBill);
        
        bills = this.billService.getBills();
        assert this.billService.getBills().size() == 1;
        bill = bills.get(0);
        assert bill.getAmount() == 200000;
        assert bill.getDueDateDDMMYYYY().equals("15/09/2025");
        assert bill.getProvider().equals("VIETTEL");
    }

    @Test
    public void testPayBillSuccess() {
        List<BillModel> bills = this.billService.getBills();
        BillModel bill = bills.get(0);

        assert this.billService.payBill(bill.getId());

        bills = this.billService.getBills();
        bill = bills.get(0);
        assert bill.getStatus() == BillStatus.PAID;
    }

}
