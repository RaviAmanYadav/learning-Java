class Student {
    String name;
    int age;

    Student(String name) {
        this.name = name;
    }
}

class StudentAdd {
    public static void main(String[] args) {
        Student s = new Student("Aman");
        System.out.println(s.name);
    }
}