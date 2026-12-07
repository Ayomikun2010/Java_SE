package oop.inheritance;

public class Main {

    public static void main(){

        // Create a Doctor object
        Doctor doctor1 = new Doctor("Dr. James");

        // Create a Nurse object
        Nurse nurse1 = new Nurse("Mary");

        // Create a Patient object
        Patient patient1 = new Patient("John", "Headache and fever");

        // 1. Patient arrives and reports symptoms
        System.out.println("=== PATIENT ARRIVES ===");

        patient1.makeComplaints();

        // 2. Doctor collects the patient's symptoms
        System.out.println("\n=== DOCTOR CONSULTATION ===");

        String symptoms = doctor1.collectSymptoms(patient1);

        System.out.println("Symptoms collected: " + symptoms);

        // 3. Doctor records a diagnosis
        doctor1.makeDiagnosis(patient1, "Example diagnosis");

        // 4. Nurse records the patient's BMI
        System.out.println("\n=== NURSE RESPONSIBILITIES ===");

        nurse1.collectBmi(patient1, 24.5);

        // 5. Nurse administers medication
        nurse1.administerDrugs(
                patient1,
                "Example medication"
        );

        // 6. Patient rests
        System.out.println("\n=== PATIENT REST ===");

        patient1.restInHospital();

        // 7. All three can use inherited Human methods
        System.out.println("\n=== COMMON HUMAN BEHAVIOURS ===");

        doctor1.sleep();
        nurse1.eat();
        patient1.walk();
    }

    }

