//class Student {
//    String name;
//
//    // constructor
//    Student(String name) {
//        this.name = name;
//    }
//
//    public static void main(String[] args) {
//        Student s1 = new Student("Vishnu");
//        System.out.println("Name :" + s1.name);
//    }
//}
// Defualt constructor
//class Student {
//    String name;
//    int age;
//}
//
//public class Main {
//    public static void main(String[] args) {
//        Student s = new Student();
//        System.out.println(s.name);
//        System.out.print(s.age);
//    }
//}

// parameterized constructor
class Geeks {
    String name;
    int id;

    //parameterized constructor
    Geeks(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public static void main(String[] args) {
        Geeks obj = new Geeks("Aman", 101);
        System.out.println("Name : " + obj.name);
        System.out.println("ID : " + obj.id);
    }
}