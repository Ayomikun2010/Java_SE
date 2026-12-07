package oop.inheritance;

public class Nurse extends Human {


    public Nurse(String name){

    }
    public void administerDrugs(Patient patient, String drug){
        System.out.println(getName() + " is administering " + drug + " to " + patient.getName());

        patient.takeTreatment(drug);
    }

    public void administerInjections(Patient patient, String injection){
        System.out.println(getName() + " is administering " + injection + " to " + patient.getName());
        patient.takeTreatment(injection);
    }

    public void collectBmi(Patient patient, double bmi) {

        System.out.println(getName() + " recorded " + patient.getName() + " BMI as " + bmi);
    }
}
