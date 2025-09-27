package week2_assignments;

import java.util.Scanner;

public class calculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean exit = false;
        while (!exit) {
            System.out.print("Enter first number: ");
            int n1 = sc.nextInt();
            System.out.print("Enter second number: ");
            int n2 = sc.nextInt();
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("Result: " + (n1 + n2));
                    break;
                case 2:
                    System.out.println("Result: " + (n1 - n2));
                    break;
                case 3:
                	System.out.println("Result: " + (n1 * n2));
                    break;
                case 4:
                    if (n2 != 0) {
                        System.out.println("Result: " + (n1 / n2));
                    } else {
                        System.out.println("Error: Division by zero");
                    }
                    break;
                case 5:
                    System.out.println("Exiting...");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        }
    }
}