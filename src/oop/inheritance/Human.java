package oop.inheritance;

public class Human {

    private String name;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void sleep(){
        System.out.println(name + " is sleeping.");
    }

    public void walk(){
        System.out.println(name + " is walking.");
    }

    public void eat(){
        System.out.println(name + " is eating.");
    }


}
