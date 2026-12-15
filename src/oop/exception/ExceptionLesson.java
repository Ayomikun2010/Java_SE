package oop.exception;

import java.util.Scanner;

public class ExceptionLesson {
//    public static void main(String[] args){
//        System.out.println("Starting");
//        int port = Integer.parseInt("Bola Ahmed Tinubu");
//        System.out.println("Port is: " + port);
//        System.out.println("finished");
//    }

    public static void main(String[] args){
        try{
            recursiveMethodToTestException();
        }catch(NumberFormatException exception){
            System.out.println("We caught you Bad Guy:: "+ exception.getLocalizedMessage());

            System.out.println("Here is another chance to try again");
           try {
               recursiveMethodToTestException("Retry");
           }catch(NumberFormatException excep){
               System.out.println("We caught you again, A SERIAL BADDER GUY:: "+ excep.getMessage());
           }
        }
    }

    private static void recursiveMethodToTestException(){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter amount for us to process");
        String valueEntered = scan.nextLine();
        System.out.println("Starting");
        int amount = Integer.parseInt(valueEntered);
        System.out.println("Amount Entered is: " + amount);
        System.out.println("finished");
    }

    private static void recursiveMethodToTestException(String msg){
        Scanner scan = new Scanner(System.in);
        System.out.println(msg + " To Enter amount for us to process");
        String valueEntered = scan.nextLine();
        System.out.println("Starting");
        int amount = Integer.parseInt(valueEntered);
        System.out.println("Amount Entered is: " + amount);
        System.out.println("finished");
    }

//    public static void main() {
//
//    }
}
