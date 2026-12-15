package newtest;

public class EmployeeMain {

    public static void main(String[] args) {

        try {

            Employee employee = new Employee("Samuel", "EMP001", 50000);
            SalaryCalculator calculator = new SalaryCalculator();
            employee.displayDetails();
            double salaryWithoutAllowance = calculator.calculateSalary(employee.getBasicSalary());

            System.out.println("Salary without allowance: " + salaryWithoutAllowance);
            double salaryWithAllowance = calculator.calculateSalary(employee.getBasicSalary(), 10000);

            System.out.println("Salary with allowance: " + salaryWithAllowance);

        } catch (IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }

    }

}
