
class Student {

    // Private variable
    private int age;

    // Getter method
    public int getAge() {
        return age;
    }

    // Setter method with validation
    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Invalid age");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Student s = new Student();

        // Set valid age
        s.setAge(20);
        System.out.println("Age: " + s.getAge());

        // Attempt to set invalid age
        s.setAge(-5);
        System.out.println("Age: " + s.getAge());
    }
}