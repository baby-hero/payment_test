package com.paymentsystem;

import java.util.Scanner;

import com.paymentsystem.models.BillModel;
import com.paymentsystem.models.CustomerModel;
import com.paymentsystem.services.BillService;
import com.paymentsystem.services.CustomerService;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Payment Application!");
        
        CustomerModel customerModel = new CustomerModel();
        CustomerService customerService = new CustomerService(customerModel);
        BillService billService = new BillService(customerModel);
        String addBill = "ADD_BILL INTERNET 100000 30/08/2025 VNPT";
        String[] parts = addBill.split(" ");
        BillModel bill = BillModel.getNewBill(parts);
        billService.addBill(bill);

        Scanner scanner = new Scanner(System.in);
        printHelp();
        String line, command;
        while (true) {
            System.out.println("\nEnter a command:");
            line = scanner.nextLine();
            parts = line.split(" ");
            command = parts[0].toUpperCase();
            try {
                switch (command) {
                    case "CASH_IN":
                        if (parts.length == 2) {
                            long amount = Long.parseLong(parts[1]);
                            System.out.println(customerService.cashIn(amount));
                        } else {
                            System.out.println("Invalid command: " + command + ". Please try again.");
                        }
                        break;

                    case "ADD_BILL":
                        BillModel newbill = BillModel.getNewBill(parts);
                        if (bill != null) {
                            if (!billService.addBill(newbill)) {
                                System.out.println("Invalid bill details. Please try again.");
                                break;
                            }
                            System.out.println("Bill added successfully.");
                        } else {
                            System.out.println("Invalid command: " + command + ". Please try again.");
                        }
                        break;
                    case "UPDATE_BILL":
                        BillModel updateBill = BillModel.getUpdateBill(parts);
                        if (updateBill != null) {
                            if (!billService.updateBill(updateBill)) {
                                System.out.println("Invalid bill details. Please try again.");
                                break;
                            }
                            System.out.println("Bill updated successfully.");
                        } else {
                            System.out.println("Invalid command: " + command + ". Please try again.");
                        }
                        break;
                    case "DELETE_BILL":
                        if (parts.length == 2) {
                            long billId = Long.parseLong(parts[1]);
                            if (!billService.removeBill(billId)) {
                                System.out.println("Bill with ID " + billId + " failed to delete.");
                                break;
                            }
                            System.out.println("Bill deleted successfully.");
                        } else {
                            System.out.println("Invalid command: " + command + ". Please try again.");
                        }
                        break;
                    case "LIST_BILL":
                        if (parts.length == 1) {
                            System.out.println(billService.printListBill());
                        } else {
                            System.out.println("Invalid command: " + command + ". Please try again.");
                        }
                        break;
                    case "SEARCH_BILL":
                        if (parts.length == 2) {
                            long billId = Long.parseLong(parts[1]);
                            System.out.println(billService.printBillByBillId(billId));
                        } else {
                            System.out.println("Invalid command: " + command + ". Please try again.");
                        }
                        break;
                    case "PAY_BILL":
                        if (parts.length == 2) {
                            long billId = Long.parseLong(parts[1]);
                            if (!billService.payBill(billId)) {
                                System.out.println("Bill with ID " + billId + " failed to pay.");
                                break;
                            }
                            System.out.println("Bill paid successfully.");
                        } else {
                            System.out.println("Invalid command: " + command + ". Please try again.");
                        }
                    case "HELP":
                        printHelp();
                        break;

                    case "EXIT":
                        System.out.println(command);
                        scanner.close();
                        return;
                    default:
                        System.out.println("Unknown command: " + command);
                        printHelp();
                }
            } catch (Exception e) {
                System.out.println("Invalid command: " + command + ". Please try again.");
            }
        }
    }
    private static void printHelp() {
        System.out.println("Available commands:");
        System.out.println("CASH_IN <amount> - Add money to the account, Example: CASH_IN 1000000");
        System.out.println("ADD_BILL <TYPE> <AMOUNT> <DUE_DATE> <PROVIDER> - Add a new bill, supported TYPE [ELECTRIC, WATER, INTERNET], Example: ADD_BILL INTERNET 100000 30/08/2025 VNPT");
        System.out.println("UPDATE_BILL <ID> <AMOUNT> <DUE_DATE> <PROVIDER> - Update an existing bill, Example: UPDATE_BILL 1 200000 15/09/2025 VNPT");
        System.out.println("DELETE_BILL <ID> - Delete a bill by its ID, Example: DELETE_BILL 1");
        System.out.println("LIST_BILL - List all your current bills");
        System.out.println("SEARCH_BILL <ID> - Search for a bill by its ID, Example: SEARCH_BILL 1");
        System.out.println("HELP - Display available commands");
        System.out.println("EXIT - Exit the application");
    }
}
