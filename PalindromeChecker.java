import java.util.*;

interface PalindromeStrategy{
    boolean checker(String str);
}

class ReverseStrategy implements PalindromeStrategy{

    public boolean checker(String str){

        String rev = new StringBuilder(str).reverse().toString();

        return str.equals(rev);
    }
}

public class PalindromeChecker {

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        PalindromeStrategy strategy = new ReverseStrategy();

        while(true){

            System.out.println("===================================================");
            System.out.println("|| Welcome to the PALINDROME CHECKER APPLICATION ||");
            System.out.println("===================================================");
            System.out.println("Version : 1.0");
            System.out.println("Author : Harshal");
            System.out.println();

            System.out.println("Press 'E' to Exit");
            System.out.println("Or Press Any Key To Continue");

            String input = sc.nextLine();

            if(input.equalsIgnoreCase("E"))
                break;

            System.out.println("Enter the string to check");

            String str = sc.nextLine();

            boolean result = strategy.checker(str);

            if(result)
                System.out.println("The String is a Palindrome");
            else
                System.out.println("The String is not a Palindrome");

            System.out.println();
        }

        System.out.println("Thanks For Using The App");
        System.out.println("Exiting...");
    }
}