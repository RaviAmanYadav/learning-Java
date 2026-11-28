import java.util.Scanner;

public class JavaArray {
    public static void main(String[] args) {
        int[] arr = new int[5];
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < arr.length; i++) {
            System.out.print("Enter the value for " + (i + 1) + "=>");
            arr[i] = sc.nextInt();
        }
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.print("Enter the number of student you want to enter =>");
        int size = sc.nextInt();
        String[] name = new String[size];
        for (int i = 0; i < name.length; i++) {
            System.out.print("Enter the name of the student " + (i + 1) + "=>");
            name[i] = sc.nextLine();
        }
        for (String stu : name) {
            System.out.print(stu + " ");
        }

        sc.close();
    }
}
