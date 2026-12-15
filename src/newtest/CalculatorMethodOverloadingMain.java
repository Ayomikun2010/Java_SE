package newtest;

public class CalculatorMethodOverloadingMain {
    public static void main(String[] args) {
        CalculatorMethodOverloading calculator = new CalculatorMethodOverloading();
        int firstAnswer = calculator.add(10, 20);
        System.out.println("First answer: " + firstAnswer);
        int secondAnswer = calculator.add(10, 20, 30);
        System.out.println("Second answer: " + secondAnswer);
        double thirdAnswer = calculator.add(5.5, 4.5);
        System.out.println("Third answer: " + thirdAnswer);

    }
}
