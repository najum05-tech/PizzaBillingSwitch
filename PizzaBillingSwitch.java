import java.util.Scanner;

public class PizzaBillingSwitch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int bill = 0;
        String size = "";

        // ====== Pizza Size using switch ======
        while (true) {
            System.out.print("Enter pizza size (small, medium, large): ");
            size = sc.next().toLowerCase();

            switch (size) {
                case "small":
                    bill = 100;
                    break;
                case "medium":
                    bill = 200;
                    break;
                case "large":
                    bill = 300;
                    break;
                default:
                    System.out.println("❌ Invalid size, try again!");
                    continue;  // repeat until valid
            }
            break; // exit loop when valid size chosen
        }

        // ====== Pepperoni ======
        while (true) {
            System.out.print("Do you want pepperoni? (yes/no): ");
            String pepperoni = sc.next().toLowerCase();

            if (pepperoni.equals("yes")) {
                if (size.equals("small")) {
                    bill += 30;
                } else { // medium or large
                    bill += 50;
                }
                break;
            } else if (pepperoni.equals("no")) {
                break;
            } else {
                System.out.println("❌ Invalid input, try again!");
                continue;
            }
        }

        // ====== Extra Cheese ======
        while (true) {
            System.out.print("Do you want extra cheese? (yes/no): ");
            String cheese = sc.next().toLowerCase();

            if (cheese.equals("yes")) {
                bill += 20;
                break;
            } else if (cheese.equals("no")) {
                break;
            } else {
                System.out.println("❌ Invalid input, try again!");
                continue;
            }
        }

        // ====== Final Bill ======
        System.out.println("\n===== Final Bill =====");
        System.out.println("Total Amount = " + bill + " Rs");
    }
}
