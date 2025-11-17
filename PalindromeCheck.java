//4. Write a program to check if an input string is a palindrome (reads the same forwards and backwards).///

import java.util.Scanner;

public class PalindromeCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        

        String reversed = new StringBuilder(str).reverse().toString();
        
        if (str.equalsIgnoreCase(reversed)) {
            System.out.println("The word " + str + " is a palindrome.");
        } else {
            System.out.println("The word " + str + " is not a palindrome.");
        }
    

        sc.close();
        }
    }


