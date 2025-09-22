import java.util.Scanner;
public class Lab05_01_ShipCostCalculator {
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       String trash = "";
       double item = 0;
       double shippingCost = 0;
       double total = 0;

       System.out.print("Enter your item cost: " );

       if(in.hasNextDouble()) {
           item = in.nextDouble();
           in.nextLine();
       } else {
           trash = in.nextLine();
           System.out.println("\n Invalid input. Retry and enter a number.");
           return;
       }

       if(item < 100) {
           shippingCost = item * .02;
       }
       total = item + shippingCost;
       System.out.println("The cost of shipping is: " + shippingCost);
       System.out.println("Your total cost with shipping is: " + total);
    }
}
