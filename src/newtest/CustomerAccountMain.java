package newtest;

public class CustomerAccountMain {
    public static void main(String[] args) {
        CustomerAccount customer = new CustomerAccount("Samuel", "1234", 50000);
        ATM atm = new ATM();
        atm.withdraw(customer, "1234", 10000);
        atm.withdraw(customer, "9999", 5000);
        atm.withdraw(customer, "1234", 60000);
        atm.withdraw(customer, "1234", -200);
        atm.checkBalance(customer, "1234");

    }
}
