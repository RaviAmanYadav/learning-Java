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
//class Geeks {
//    String name;
//    int id;
//
//    //parameterized constructor
//    Geeks(String name, int id) {
//        this.name = name;
//        this.id = id;
//    }
//
//    public static void main(String[] args) {
//        Geeks obj = new Geeks("Aman", 101);
//        System.out.println("Name : " + obj.name);
//        System.out.println("ID : " + obj.id);
//    }
//}

class Geeks {
    String name;

    Geeks(String name) {
        this.name = name;
    }

    //copy constructor
    Geeks(Geeks obj) {
        this.name = obj.name;
    }

    public static void main(String[] args) {
        Geeks obj1 = new Geeks("Aman");
        Geeks obj2 = new Geeks(obj1);
        System.out.println(obj1.name);
        System.out.println(obj2.name);
    }
}