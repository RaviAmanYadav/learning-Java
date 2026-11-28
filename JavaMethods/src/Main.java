import java.util.Scanner;

//public class Main{

/// /    public void printMessage(){
/// /        System.out.println("Hello! I am learning Java");
/// /    }
/// /    public static void main(String[] args){
/// /        Main m = new Main();
/// /        m.printMessage();
/// /    }
//
//    int add(int a, int b){
//        return a+b;
//    }
//    static int multiply(int a, int b){
//        return a*b;
//    }
//
//    public static void main(String[] args){
//        Main m = new Main();
//        System.out.println("Add =>"+m.add(10,20));
//
//        // calling static method
//        System.out.println("Multiply Static methods => "+Main.multiply(10,20));
//    }
//}

public class Main {

    int add(int a, int b) {
        return a + b;
    }

    int sub(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        Main m = new Main();
        Scanner scanner = new Scanner(System.in);
        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();
        System.out.print("1. Add");
        System.out.print("2. Sub");
        System.out.print("Enter your choice =>");
        int choice = scanner.nextInt();
        if (choice == 1) {
            System.out.println("Add => " + m.add(num1, num2));
        } else {
            System.out.println("Sub => " + m.sub(num1, num2));
        }
    }
}