package newtesttwo.schoolmangement;

public class Person {
    private String Name;
    private int Age;
    private String Email;

    public void Person (String Name, int Age, String Email){
        this.Name = Name;
        this.Age = Age;
        this.Email = Email;
    }

    public void displayDetails(){
        System.out.println("The name of the person is "+ Name);
        System.out.println("The age of the person is "+ Age);
        System.out.println("The email of the person is "+ Email);
    }
}
