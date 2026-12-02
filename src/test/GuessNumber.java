//package test;
//
//import java.util.Scanner;
//
//public class GuessNumber {
//    public static void guesser() {
//        Scanner scanner = new Scanner(System.in);
//        int randomNum = (int) (Math.random() * 1000) + 1;
//        System.out.println("Guess a number");
//        int collect = scanner.nextInt();
//        if (collect == randomNum) {
//            System.out.println(" Congratulations, you guessed the number!");
//        } else if (collect < randomNum) {
//            System.out.println("Wrong! number is too low");
//        } else if (collect > randomNum) {
//            System.out.println("Wrong! number is too high");
//        }
//
//        }
//
//    }
//
//
//    public static void main () {
//        GuessNumber.guesser();
//    }
