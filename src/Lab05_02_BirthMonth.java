import java.util.Scanner;
public class Lab05_02_BirthMonth {
    public static void main(String[] args) {
       Scanner in = new Scanner(System.in);
       String trash = "";
       int birthMonth = 0;

       System.out.print("Enter your birth month (1 - 12): ");

       if(in.hasNextInt()){
           birthMonth = in.nextInt();
           in.nextLine();
       } else {
            trash = in.nextLine();
            System.out.println("\n Invalid input. Try again and enter a valid input.");
            return;
       }

       if(birthMonth > 0 && birthMonth < 13) {
           System.out.println("Your birth month is: " + birthMonth);
       } else {
           System.out.println("Invalid number. Try again and enter a number between 1 and 12.");
       }
    }
}
