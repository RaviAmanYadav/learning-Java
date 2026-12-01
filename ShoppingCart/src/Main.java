import java.security.Principal;
import java.util.Scanner;

class Price {
    int price, totalPrice;

    public int calculation(int qty, Scanner sc) {
        System.out.print("What is the price of per item => ");
        price = sc.nextInt();
        totalPrice = price * qty;
        return totalPrice;
    }
}

class Menu {
    String itemName;
    int qty;
    Price price = new Price();

    public void displayMenu(Scanner sc) {
        System.out.print("What you like to buy => ");
        itemName = sc.nextLine();
        System.out.print("How many quantity do you want => ");
        qty = sc.nextInt();
        int totalPrice = price.calculation(qty, sc);
        System.out.print("Product =>" + itemName);
        System.out.print("Total Price =>" + totalPrice);
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Menu menu = new Menu();
        menu.displayMenu(sc);
        sc.close();
    }
}