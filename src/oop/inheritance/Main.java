package oop.inheritance;

public class Main {

    public static void main(){
        Doctor doctor1 = new Doctor("Dr. James");

        Nurse nurse1 = new Nurse("Mary");

        Patient patient1 = new Patient("John", "Headache and fever");

        System.out.println("PATIENT ARRIVES");

        patient1.makeComplaints();

        System.out.println("DOCTOR CONSULTATION");

        String symptoms = doctor1.collectSymptoms(patient1);

        System.out.println("Symptoms collected: " + symptoms);

        doctor1.makeDiagnosis(patient1, "Example diagnosis");

        System.out.println("NURSE RESPONSIBILITIES");

        nurse1.collectBmi(patient1, 24.5);

        nurse1.administerDrugs(patient1, "Example medication");

        System.out.println("PATIENT REST");

        patient1.restInHospital();

        System.out.println("HUMAN");

        doctor1.sleep();
        nurse1.eat();
        patient1.walk();
    }

    }

