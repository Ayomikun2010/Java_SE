package test;

public class Cylinder {
    private double radius;
    private double height;

    public void setRadius(double radius){
        this.radius = 1;
        if (radius < 0){
            this.radius = radius;
        } else {
            System.out.println("Radius must be a positive number");
        }
    }

    public double getRadius(){
        return this.radius;
    }

    public void setHeight(double height){
        this.height = 1;
        if (height > 0) {
            this.height = height;
        } else {
            System.out.println("Height must be a positive number");
        }
    }

    public double getHeight(){
        return this.height;
    }

    public double calculateVolume() {
//        V = pi * r^2 * h
        return Math.PI * radius * radius * height;
    }
}


 class TestCylinder {

     public static void main(String[] args) {

         Cylinder cylinder1 = new Cylinder();
         System.out.println(cylinder1.getRadius());
         System.out.println(cylinder1.getHeight());

         cylinder1.setRadius(5);
         cylinder1.setHeight(10);
         System.out.println(cylinder1.getRadius());
         System.out.println(cylinder1.getHeight());


     }
 }