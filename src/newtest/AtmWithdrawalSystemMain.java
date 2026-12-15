package newtest;

public class AtmWithdrawalSystemMain {
        public static void main(String[] args) {
            AtmWithdrawalSystem acct = new AtmWithdrawalSystem("Samuel","123456789");
            acct.displayAccountDetails();
            acct.deposit(50000);
            acct.deposit(20000, "Salary payment");
            acct.checkBalance();
            acct.withdraw(10000);
            acct.withdraw(5000, "Shopping");
            acct.checkBalance();
            acct.displayAccountDetails();
        }
    }

