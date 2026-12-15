package newtest;

public class Employee {
    private String employeeName;
    private String employeeID;
    private double basicSalary;


    public Employee(String employeeName, String employeeID, double basicSalary) {

        if (basicSalary < 0) {
            throw new IllegalArgumentException("Basic salary cannot be negative.");
        }
        this.employeeName = employeeName;
        this.employeeID = employeeID;
        this.basicSalary = basicSalary;
    }

    public String getEmployeeName() {
        return employeeName;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    public void displayDetails() {
        System.out.println("Employee Name: " + employeeName);
        System.out.println("Employee ID: " + employeeID);
        System.out.println("Basic Salary: " + basicSalary);
    }
}



class SalaryCalculator {
    public double calculateSalary(double basicSalary) {
        if (basicSalary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative.");
        }
        return basicSalary;
    }

    public double calculateSalary(double basicSalary, double allowance) {
        if (basicSalary < 0) {
            throw new IllegalArgumentException("Basic salary cannot be negative.");
        }
        if (allowance < 0) {
            throw new IllegalArgumentException("Allowance cannot be negative.");
        }
        return basicSalary + allowance;
    }

}

