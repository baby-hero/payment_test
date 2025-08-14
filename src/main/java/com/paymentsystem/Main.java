package com.paymentsystem;

import java.util.Scanner;

import com.paymentsystem.models.CustomerModel;
import com.paymentsystem.services.CustomerService;

public class Main {
    public static void main(String[] args) {
        System.out.println("Welcome to the Payment Application!");
        
        CustomerModel customerModel = new CustomerModel();
        CustomerService customerService = new CustomerService(customerModel);

        Scanner scanner = new Scanner(System.in);
        printHelp();
        while (true) {
            System.out.println("Enter a command:");
            String line = scanner.nextLine();
            String[] parts = line.split(" ");
            String command = parts[0].toUpperCase();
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
        System.out.println("HELP - Display available commands");
        System.out.println("EXIT - Exit the application");
    }
}
