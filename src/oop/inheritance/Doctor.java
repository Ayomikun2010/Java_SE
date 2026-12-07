package oop.inheritance;

public class Doctor extends Human {


    public Doctor(String name){

    }

    public String collectSymptoms(Patient patient){

        System.out.println(getName() + " is collecting symptoms from " + patient.getName());

        return patient.getSymptoms();
    }


    public void makeDiagnosis(Patient patient, String diagnosis){
        System.out.println(getName() + " is making a diagnosis for " + patient.getName());

        patient.receiveDiagnosis(diagnosis);
    }
//
//    public void makeDiagnosis(Patient patient1, String exampleDiagnosis) {
//
//    }
}
