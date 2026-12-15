package newtest;

import java.util.ArrayList;

public class AtmWithdrawalSystem {
    private String accountHolderName;
    private String accountNumber;
    private double balance;

    private ArrayList<String> transactionHistory = new ArrayList<>();

    public AtmWithdrawalSystem(String accountHolderName, String accountNumber) {
        this.accountHolderName = accountHolderName;
        this.accountNumber = accountNumber;
        this.balance = 0;
    }

    public void deposit(double amount) {
        deposit(amount, "Normal deposit");
    }

    public void deposit(double amount, String description) {
        if (amount <= 0) {

            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }
        balance = balance + amount;
        transactionHistory.add("Deposit: ₦" + amount + " | Description: " + description);
        System.out.println("Deposit successful.");
    }

    public void withdraw(double amount) {
        withdraw(amount, "Normal withdrawal");
    }

    public void withdraw(double amount, String description) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }
        if (amount > balance) {
            throw new IllegalStateException("Insufficient balance.");
        }
        balance = balance - amount;
        transactionHistory.add("Withdrawal: ₦" + amount + " | Description: " + description);
        System.out.println("Withdrawal successful.");
    }

    public void checkBalance() {
        System.out.println("Current Balance: ₦" + balance);
    }

    public double getBalance() {
        return balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void displayAccountDetails() {
        System.out.println("\nAccount Details");
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Balance: ₦" + balance);
        System.out.println("\nTransaction History:");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions recorded.");
        } else {
            for (String transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
    }
}
