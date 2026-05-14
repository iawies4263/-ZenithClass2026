import java.util.Scanner;

public class Exercise3 {
    public static void main(String[] args) {
        // Create a Scanner object to read user input
        Scanner scanner = new Scanner(System.in);

        // Mock current year for calculation logic
        int currentYear = 2026;

        // Prompt user and read String input
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();

        // Prompt user and read integer input
        System.out.print("Enter your age: ");
        int age = scanner.nextInt();

        // Prompt user and read graduation year
        System.out.print("Enter graduation year: ");
        int gradYear = scanner.nextInt();

        // Consume the leftover newline character to prevent resource bugs
        scanner.nextLine();

        // Calculate the remaining years until graduation
        int yearsToGraduation = gradYear - currentYear;

        // Print structured personalized output
        System.out.println();
        System.out.println("Welcome, " + name + "!");
        System.out.println("You are " + age + " years old.");
        System.out.println("You will graduate in " + yearsToGraduation + " years.");

        // Close the scanner instance to prevent memory leaks
        scanner.close();
    }
}