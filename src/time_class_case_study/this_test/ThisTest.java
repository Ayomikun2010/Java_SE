package time_class_case_study.this_test;

public class ThisTest {

    public static class SimpleTime {

        private int hour;   // 0 - 23
        private int minute; // 0 - 59
        private int second; // 0 - 59


        public SimpleTime(int hour, int minute, int second) {

            this.hour = hour;
            this.minute = minute;
            this.second = second;
        }

        public String buildString() {

            return String.format("%s\n%s",
                    this.toUniversalString(),
                    "toUniversalString: " + toUniversalString());
        }

        public String toUniversalString() {

            return String.format("%02d:%02d:%02d",
                    this.hour, this.minute, this.second);
        }
    }
}
