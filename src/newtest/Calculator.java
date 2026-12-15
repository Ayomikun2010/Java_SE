package newtest;


public class Calculator {
    public static void main() {
        try {
            divide(5, 0);
        } catch (ArithmeticException exception) {
System.out.println("division can not be done: "+ exception.getLocalizedMessage());
        }
    }

    public static int divide(int num1, int num2) {
        return num1 / num2;
    }
}