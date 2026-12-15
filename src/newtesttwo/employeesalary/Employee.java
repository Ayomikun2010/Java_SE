package newtesttwo.employeesalary;

public class Employee {
    private String employeeName;
    private String employeeID;
    private double basicSalary;

public Employee(String employeeName, String employeeID, double basicSalary){
    this.employeeName = employeeName;
    this.employeeID = employeeID;
    this.basicSalary = basicSalary;
}

public double calculateSalary(){
    return this.basicSalary;
}

    public void displayDetails(){
        System.out.println("the employee name is: "+ employeeName);
        System.out.println("the employee id is: "+ employeeID);
        System.out.println("the employee salary is: "+ basicSalary);
    }
}
