import java.util.Scanner;
public class Lab05_04_TheaterKiosk {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String trash = "";
        int age = 0;

        System.out.print("Enter your age: ");

        if(in.hasNextInt()) {
            age = in.nextInt();
        } else {
            trash = in.nextLine();
            System.out.println("Invalid input. Try again and enter a whole number.");
            return;
        }

        if(age >= 21) {
            System.out.println("You get a wrist band.");
        }
    }
}
