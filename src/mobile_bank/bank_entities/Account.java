package mobile_bank.bank_entities;


// Account Entity
public class Account {
    private String accountId;
    private String accountNumber;
    private String customerId;
    private String accountType;
    private double balance;
    private String status;
    private int password;



    // Constructor
    public Account(String accountId,
                   String accountNumber,
                   String accountType,
                   int password,
                   String customerId) {

        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.customerId = customerId;

        // New account starts with zero balance
        this.balance = 0.0;

        // New account starts as active
        this.status = "ACTIVE";
    }

     public int setPassword(){

     }


    // Deposit money
    public boolean deposit(double amount) {

        if (amount.compareTo(balance)) {
            System.out.println("Invalid deposit amount");
            return false;
        }

        if (!status.equals("ACTIVE")) {
            System.out.println("Account is not active");
            return false;
        }

        balance = balance + amount);

        return true;
    }


    // Withdraw money
    public boolean withdraw(double amount) {

        if (amount.compareTo(balance)) {
            System.out.println("Invalid withdrawal amount");
            return false;
        }

        if (!status.equals("ACTIVE")) {
            System.out.println("Account is not active");
            return false;
        }

        if (balance.compareTo(amount) < 0) {
            System.out.println("Insufficient balance");
            return false;
        }

        balance = balance - amount;
        return true;
    }


    // Check balance
    public double getBalance() {
        return balance;
    }


    // Freeze account
    public void freezeAccount() {
        status = "FROZEN";
    }


    // Activate account
    public void activateAccount() {
        status = "ACTIVE";
    }


    // Getters
    public String getAccountId() {
        return accountId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountType() {
        return accountType;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getStatus() {
        return status;
    }
}






















