package com.paymentsystem.models;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class BillModel {
    private long id;
    private BillType type;
    private long amount;
    private LocalDate dueDate;
    private BillStatus status;
    private String provider;
    private static long nextId = 1;

    public BillModel() {}

    public BillModel(long id, BillType type, long amount, LocalDate dueDate, BillStatus status, String provider) {
        this.id = id;
        this.type = type;
        this.amount = amount;
        this.dueDate = dueDate;
        this.status = status;
        this.provider = provider;
    }

    public static BillModel getNewBill(String[] parts) {
        if (parts.length < 5) {
            return null;
        }
        BillModel resultModel = new BillModel();
        
        resultModel.id = BillModel.getNextBillId();
        resultModel.type = BillType.valueOf(parts[1]);
        resultModel.amount = Long.parseLong(parts[2]);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        resultModel.dueDate = LocalDate.parse(parts[3], formatter);
        resultModel.status = BillStatus.NOT_PAID;
        resultModel.provider = parts[4];

        return resultModel;
    }

    public static BillModel getUpdateBill(String[] parts) {
        if (parts.length < 5) {
            return null;
        }
        BillModel resultModel = new BillModel();
        
        resultModel.id = Long.parseLong(parts[1]);
        resultModel.type = null;
        resultModel.amount = Long.parseLong(parts[2]);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        resultModel.dueDate = LocalDate.parse(parts[3], formatter);
        resultModel.status = null;
        resultModel.provider = parts[4];

        return resultModel;
    }

    public static long getNextBillId() { 
        return BillModel.nextId++;
    }

    public boolean validateNewBill() {
        if (this.amount <= 0) {
            return false;
        }

        if (this.isValidDueDate() == false) {
            return false;
        }
        //...
        return true;
    }
    public boolean validateUpdateBill() {
        if (this.id <= 0) {
            return false;
        }

        if (this.amount <= 0) {
            return false;
        }

        if (this.isValidDueDate() == false) {
            return false;
        }
        //...
        return true;
    }
    public boolean isValidDueDate() {
    return this.dueDate != null && !this.dueDate.isBefore(LocalDate.now());
}
    public long getId() {
        return this.id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public BillType getType() {
        return this.type;
    }

    public long getAmount() {
        return this.amount;
    }

    public void setAmount(long amount) {
        this.amount = amount;
    }

    public LocalDate getDueDate() {
        return this.dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getDueDateDDMMYYYY() {
        if (this.dueDate == null) {
            return "Null";
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return this.dueDate.format(formatter);
    }

    public BillStatus getStatus() {
        return this.status;
    }

    public void setStatus(BillStatus status) {
        this.status = status;
    }

    public String getProvider() {
        return this.provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public static String getHeader() {
        return "BILL NO.\t\tTYPE\t\tAMOUNT\t\tDUE DATE\t\tSTATE\t\tPROVIDER";
    }

    public String toString() {
        return this.id + ".\t\t" + this.type + "\t\t" + this.amount + "\t\t" + this.getDueDateDDMMYYYY() + "\t\t" + this.status + "\t\t" + this.provider;
    }
}
