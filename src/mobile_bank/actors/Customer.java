//package mobile_bank.actors;
//
//import mobile_bank.bank_entities.Account;
//import mobile_bank.bank_entities.Beneficiary;
//
//import java.util.ArrayList;
//
//public class Customer {
//    private String customerId;
//    private String firstName;
//    private String lastName;
//    private String email;
//    private String phoneNumber;
//
//
//    private ArrayList<Account> accounts;
//
//
//    private ArrayList<Beneficiary> beneficiaries;
//
//
//
//    public Customer(String customerId,
//                    String firstName,
//                    String lastName,
//                    String email,
//                    String phoneNumber) {
//
//        this.customerId = customerId;
//        this.firstName = firstName;
//        this.lastName = lastName;
//        this.email = email;
//        this.phoneNumber = phoneNumber;
//
//        accounts = new ArrayList<>();
//        beneficiaries = new ArrayList<>();
//    }
//
//
//
//    public void addAccount(Account account) {
//        accounts.add(account);
//    }
//
//
//
//    public void addBeneficiary(Beneficiary beneficiary) {
//        beneficiaries.add(beneficiary);
//    }
//
//
//    // Display customer information
//    public void displayCustomerDetails() {
//
//        System.out.println("Customer ID: " + customerId);
//        System.out.println("Name: " + firstName + " " + lastName);
//        System.out.println("Email: " + email);
//        System.out.println("Phone: " + phoneNumber);
//    }
//
//
//    // Getters
//    public String getCustomerId() {
//        return customerId;
//    }
//
//    public String getFirstName() {
//        return firstName;
//    }
//
//    public String getLastName() {
//        return lastName;
//    }
//
//    public ArrayList<Account> getAccounts() {
//        return new ArrayList<>(accounts);
//    }
//
//    public ArrayList<Beneficiary> getBeneficiaries() {
//        return new ArrayList<>(beneficiaries);
//    }
//}
//
