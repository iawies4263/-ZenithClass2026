public class Excersise1 {
    public static void main(String[] args) {
        // Print header
        System.out.println("=========================================");
        System.out.println("           PERSONAL PROFILE              ");
        System.out.println("=========================================");

        // Print formatted personal data
        System.out.printf("%-15s: %s%n", "Full Name", "Alex Morgan");
        System.out.printf("%-15s: %d%n", "Age", 28);
        System.out.printf("%-15s: %s%n", "Occupation", "Software Engineer");
        System.out.printf("%-15s: %s%n", "Email", "alex.morgan@email.com");
        System.out.printf("%-15s: %s%n", "City", "Columbus, OH");

        // Print footer
        System.out.println("=========================================");
    }
}