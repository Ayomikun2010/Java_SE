package oop.inheritance;

public class Patient extends Human {

    private String symptoms;
    private String diagnosis;

    public Patient(String name, String symptoms){
        this.getName();
        this.symptoms = symptoms;
//        headacheAndFever

    }

    public String getSymptoms() {
        return symptoms;

    }

    public void receiveDiagnosis(String diagnosis) {
        this.diagnosis = diagnosis;
        System.out.println(getName() + " has received the diagnosis: " + diagnosis);
    }

    public void makeComplaints(){
        System.out.println(getName() + " complains of: " + symptoms);
    }

    public void takeTreatment(String treatment){
        System.out.println(getName() + " is receiving: " + treatment);
    }

    public void restInHospital(){
            System.out.println(getName() + " is resting in the hospital.");
    }


}
