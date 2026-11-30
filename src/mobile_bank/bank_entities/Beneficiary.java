package mobile_bank.bank_entities;

public class Beneficiary {
    private String beneficiaryId;
    private String beneficiaryName;
    private String bankName;
    private int accountNumber;


    // Constructor
    public Beneficiary(String beneficiaryId,
                       String beneficiaryName,
                       String bankName,
                       String accountNumber) {

        this.beneficiaryId = beneficiaryId;
        this.beneficiaryName = beneficiaryName;
        this.bankName = bankName;
        this.accountNumber = 0;
    }


    // Display beneficiary details
    public void displayBeneficiary() {

        System.out.println("Beneficiary ID: " + beneficiaryId);
        System.out.println("Name: " + beneficiaryName);
        System.out.println("Bank: " + bankName);
        System.out.println("Account: " + accountNumber);
    }


    // Getters
    public String getBeneficiaryId() {
        return beneficiaryId;
    }

    public String getBeneficiaryName() {
        return beneficiaryName;
    }

    public int getAccountNumber() {
        return accountNumber;
    }
}
