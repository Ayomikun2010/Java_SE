package newtesttwo.schoolmangement;

public class Student extends Person {
    private String StudentID;
    private String CourseOfStudy;
    private int Level;


    public Student(String StudentID, String CourseOfStudy, int Level){
        this.StudentID = StudentID;
        this.CourseOfStudy = CourseOfStudy;
        this.Level = Level;
    }

    public String registerCourse(){
        return this.CourseOfStudy;
    }

    public void displayDetails(){
        System.out.println("the student id is: "+ StudentID);
        System.out.println("the student course of study is: "+ CourseOfStudy);
        System.out.println("the student level is: "+ Level);
    }
}
