package Day_7.Banking_System;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        BankAccountDAO dao = new BankAccountDAO();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== Banking System Menu ===");
            System.out.println("1. Create Account");
            System.out.println("2. View Account by ID");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Account ID: ");
                    int id = Integer.parseInt(scanner.nextLine().trim());

                    System.out.print("Enter Customer Name: ");
                    String name = scanner.nextLine().trim();

                    System.out.print("Enter Account Type (Savings / Current): ");
                    String type = scanner.nextLine().trim();

                    System.out.print("Enter Initial Balance: ");
                    double balance = Double.parseDouble(scanner.nextLine().trim());

                    BankAccount account = type.equalsIgnoreCase("Current")
                            ? new CurrentAccount(id, name, balance)
                            : new SavingsAccount(id, name, balance);

                    if (dao.insertAccount(account)) {
                        System.out.println("Account created successfully.");
                        account.displayAccountInfo();
                    } else {
                        System.out.println("Failed to create account.");
                    }
                }
                case 2 -> {
                    System.out.print("Enter Account ID: ");
                    int id = Integer.parseInt(scanner.nextLine().trim());

                    BankAccount account = dao.getAccountById(id);
                    if (account != null) {
                        account.displayAccountInfo();
                    } else {
                        System.out.println("Account not found.");
                    }
                }
                case 3 -> {
                    System.out.print("Enter Account ID: ");
                    int id = Integer.parseInt(scanner.nextLine().trim());

                    BankAccount account = dao.getAccountById(id);
                    if (account == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.print("Enter Deposit Amount: ");
                    double amount = Double.parseDouble(scanner.nextLine().trim());

                    try {
                        account.deposit(amount);
                        if (dao.updateBalance(account.getAccountId(), account.getBalance())) {
                            System.out.println("Deposit successful. Updated details:");
                            account.displayAccountInfo();
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Transaction failed: " + e.getMessage());
                    }
                }
                case 4 -> {
                    System.out.print("Enter Account ID: ");
                    int id = Integer.parseInt(scanner.nextLine().trim());

                    BankAccount account = dao.getAccountById(id);
                    if (account == null) {
                        System.out.println("Account not found.");
                        break;
                    }

                    System.out.print("Enter Withdrawal Amount: ");
                    double amount = Double.parseDouble(scanner.nextLine().trim());

                    try {
                        account.withdraw(amount);
                        if (dao.updateBalance(account.getAccountId(), account.getBalance())) {
                            System.out.println("Withdrawal successful. Updated details:");
                            account.displayAccountInfo();
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println("Transaction failed: " + e.getMessage());
                    }
                }
                case 5 -> {
                    System.out.println("Exiting Banking System.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }
}