package oop.thiss;

import java.time.LocalDate;
import java.util.Date;

public class ConstructorClass {

    private String constructorName;
    private LocalDate localDate;
    private static int counter;

    ConstructorClass(String nameOfCons, LocalDate dateOfInitialization){
        this(nameOfCons, dateOfInitialization, counter+1);
//        ConstructorClass(nameOfCons, dateOfInitialization, counter+1);
    }

    ConstructorClass(int counterValue){
        counter += counterValue;
    }

    ConstructorClass(String nameOfCons, LocalDate dateOfInitialization, int counter){
        this.constructorName = nameOfCons;
        this.localDate = dateOfInitialization;
//        counter += counter;
        this(counter);
    }
}
