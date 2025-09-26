import java.util.Locale;
import java.util.Scanner;

public class PartyAffiliation
{
    static void main()
    {
        String party = "";
        String trash = "";
        Scanner in = new Scanner(System.in);

        System.out.print("Enter your party affiliation (D, R, I): ");
        party = in.nextLine().toUpperCase();

        if (party.equals("R"))
        {
            System.out.println("You are a Republican Elephant.");
        }
        else if (party.equals("D"))
        {
            System.out.println("You are a Democrat Donkey.");
        }
        else if (party.equals("I"))
        {
            System.out.println("You are an Independent person.");
        }
        else
        {
            System.out.println(party + " I don't recognize that party affiliation.");
            System.out.println("Exiting the program, run program again.");
            System.exit(0);
        }
    }
}
