import java.util.Scanner;
public class Lab05_03_PartyAffiliation {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String party = "";
        System.out.print("Enter your party affiliation(D, R, I): ");
        party = in.nextLine();

        if(party.equals("D")) {
            System.out.println("\n You get a Democratic Donkey.");
        } else if (party.equals("R")) {
            System.out.println("\n You get a Republican Elephant.");
        } else if (party.equals("I")) {
            System.out.println("\n You get an Independent Man.");
        } else {
            System.out.println("\n You get an Other.");
        }
    }
}
