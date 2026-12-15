package newtesttwo.schoolmangement;

public class Teacher extends Person {
    private String staffID;
    private String department;
    private String subjectTaught;

    public Teacher(String staffID, String department, String subjectTaught){
        this.staffID = staffID;
        this.department = department;
        this.subjectTaught = subjectTaught;
    }

    public String teach(){
        return subjectTaught;
    }

    public void displayDetails(){
        System.out.println("the stuff id is: "+ staffID);
        System.out.println("the teachers department is: "+ department);
        System.out.println("the subject taught by the teachers are: "+ subjectTaught);
    }

}
