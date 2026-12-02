package time_class_case_study.this_test;

public class ThisTestMain {

    public static void main(String[] args) {

        ThisTest.SimpleTime time = new ThisTest.SimpleTime(15, 30, 19);

        System.out.println(time.buildString());
    }
}

