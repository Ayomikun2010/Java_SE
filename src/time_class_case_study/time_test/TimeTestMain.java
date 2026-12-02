package time_class_case_study.time_test;

public class TimeTestMain {
        public static void main() {

            TimeTest.Time1 myTime = new TimeTest.Time1();

            myTime.setTime(13, 5, 9);

            System.out.println(myTime.toUniversalString());

            System.out.println(myTime.toString());
        }
    }

