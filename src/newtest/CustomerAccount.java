package newtest;

public class CustomerAccount {
    private String accountHolderName;
    private String pin;
    private double balance;

    public CustomerAccount(String accountHolderName, String pin, double balance) {
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = balance;
    }

    public boolean isPinCorrect(String enteredPin) {

        return pin.equals(enteredPin);
    }

    public void withdraw(double amount) {

        if (amount <= 0) {

            throw new IllegalArgumentException(
                    "Withdrawal amount must be greater than zero.");
        }

        if (amount > balance) {

            throw new IllegalStateException("Insufficient balance.");
        }

        balance = balance - amount;
        System.out.println("Withdrawal successful.");
        System.out.println("Amount withdrawn: ₦" + amount);
    }

    public void checkBalance() {
        System.out.println("Account Holder: " + accountHolderName);
        System.out.println("Available Balance: ₦" + balance);
    }

}


class ATM {

    public boolean authenticatePin(CustomerAccount account, String enteredPin) {

        if (account.isPinCorrect(enteredPin)) {

            System.out.println("PIN authentication successful.");

            return true;

        } else {

            System.out.println("Incorrect PIN. Access denied.");

            return false;
        }
    }

    public void withdraw(CustomerAccount account, String enteredPin, double amount) {

        if (!authenticatePin(account, enteredPin)) {

            return;
        }

        try {

            account.withdraw(amount);

        } catch (IllegalArgumentException | IllegalStateException e) {

            System.out.println("Transaction failed: " + e.getMessage());
        }
    }

    public void checkBalance(CustomerAccount account, String enteredPin) {

        if (!authenticatePin(account, enteredPin)) {

            return;
        }

        account.checkBalance();
    }

}



