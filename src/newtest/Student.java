package newtest;

public class Student {
    public static void main() {
        Student student = new Student();
        student.setName("bola");
        student.setAge(15);
        student.displayDetails();

    }

        private String name;
        private int age;
        public void setAge ( int age){
            this.age = age;
        }

        public int getAge () {
            try {
                setAge(age);
            } catch (ArithmeticException exception1) {
                System.out.println("Student age must be greater than zero " +
                        exception1.getLocalizedMessage());
                System.out.println("Please enter age again");
            }
            return age;
        }

        public void setName (String name){
            this.name = name;
        }

        public String getName () {
            return this.name;
        }

        public void displayDetails () {
            this.getAge();
            this.getName();
        }

    }
