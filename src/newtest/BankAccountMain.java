package newtest;

public class BankAccountMain {

    public static void main(String[] args) {
        BankAccount account = new BankAccount("Samuel", "123456");

        try {
            account.deposit(10000);
        } catch (IllegalArgumentException exception1) {
            System.out.println("Error: " + exception1.getMessage());
        }

        try {
            account.withdraw(3000);
        } catch (IllegalArgumentException | IllegalStateException exception2) {
            System.out.println("Error: " + exception2.getMessage());
        }

        try {
            account.withdraw(20000);
        } catch (IllegalArgumentException | IllegalStateException exception3) {
            System.out.println("Error: " + exception3.getMessage());
        }

        try {
            account.deposit(-500);
        } catch (IllegalArgumentException exception4) {
            System.out.println("Error: " + exception4.getMessage());
        }
        account.checkBalance();
    }
}
