package newtest;

import java.util.Scanner;

public class NumberProcesser {
    public static void convertToInteger(String number){
        Scanner scan = new Scanner(System.in);
//        System.out.println("Enter a number");
//        String collectNum = scan.nextLine();
        System.out.println("Converting");
        int port = Integer.parseInt(number);
        System.out.println("Number entered is: "+ number);

    }

    public static void main(String[] args){

        try {
            convertToInteger("19");
        } catch (NumberFormatException exception){
            System.out.println("Hello "+ exception.getLocalizedMessage()
            );
        }
    }
}
