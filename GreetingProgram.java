///1.write a program that uses the Scanner Class 
/// and the newer IO  class to read a  users name and age, 
/// then  print a personalized greeting.///

import java.util.Scanner;

public class GreetingProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("Hello, " + name + "! You are " + age + " years old");
        sc.close();
    }
}
