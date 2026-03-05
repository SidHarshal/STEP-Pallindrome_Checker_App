import java.util.*;

public class PalindromeChecker {

    static boolean checker(String str){

        char arr[] = str.toCharArray();

        int start = 0;
        int end = arr.length - 1;

        while(start < end){

            if(arr[start] != arr[end])
                return false;

            start++;
            end--;
        }

        return true;
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);

        while(true){

            System.out.println("===================================================");
            System.out.println("|| Welcome to the PALINDROME CHECKER APPLICATION ||");
            System.out.println("===================================================");

            System.out.println("Press 'E' to Exit");
            System.out.println("Or Press Any Key To Continue");

            String input = sc.nextLine();

            if(input.equalsIgnoreCase("E"))
                break;

            System.out.println("Enter the string to check");

            String str = sc.nextLine();

            boolean result = checker(str);

            if(result)
                System.out.println("Palindrome");
            else
                System.out.println("Not Palindrome");

        }

        System.out.println("Thanks For Using The App");
    }
}