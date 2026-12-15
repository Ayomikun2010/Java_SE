package newtest;

public class BankAccount {
    private String acctName;
    private String acctNumber;
    private double balance;


    public BankAccount(String accountName, String accountNumber) {

        this.acctName = accountName;
        this.acctNumber = accountNumber;
        this.balance = 0;
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than zero.");
        }

        balance = balance + amount;
        System.out.println("Deposit successful.");
        System.out.println("Amount deposited: ₦" + amount);
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {
            throw new IllegalStateException("Insufficient balance. You cannot withdraw this amount.");
        }

        balance = balance - amount;
        System.out.println("Withdrawal successful.");
        System.out.println("Amount withdrawn: ₦" + amount);
    }

    public void checkBalance() {
        System.out.println("Current balance: ₦" + balance);
    }
    public void displayAccountDetails() {
        System.out.println("Account Name: " + acctName);
        System.out.println("Account Number: " + acctNumber);
        System.out.println("Account Balance: ₦" + balance);
    }
}



//    public void setAcctName(String name){
//        this.acctName = name;
//    }
//
//    public String getAcctName() {
//        return acctName;
//    }
//
//    public void setAcctNum(int num){
//        this.acctNumber = num;
//    }
//
//    public int getAcctNumber() {
//        return acctNumber;
//    }
//
//    public static void deposit(){
//
//    }
//
//    public void withdraw(){
//
//    }
//
//    public void checkbalance(){
//
//    }
//}
