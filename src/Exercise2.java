public class Exercise2 {
    public static void main(String[] args) {
        // Declare the numeric score variable
        double score = 87.5;

        // Mock GPA variable required for the Honor Roll check
        double gpa = 3.6;

        // Variables to hold evaluation results
        char grade;
        String feedback = "";

        // Evaluate letter grade and determine feedback
        if (score >= 90 && score <= 100) {
            grade = 'A';
            feedback = "Excellent work!";

            // Nested if to check Honor Roll eligibility
            if (gpa >= 3.5) {
                feedback += " You qualify for the Honor Roll!";
            }
        } else if (score >= 80 && score < 90) {
            grade = 'B';
            feedback = "Good job!";
        } else if (score >= 70 && score < 80) {
            grade = 'C';
            feedback = "Keep working hard to improve!";
        } else if (score >= 60 && score < 70) {
            grade = 'D';
            feedback = "You passed, but need more practice.";
        } else {
            grade = 'F';
            feedback = "Don't give up! With more practice, you will get it next time.";
        }

        // Print the final structured output
        System.out.println("Score: " + score);
        System.out.println("Grade: " + grade);
        System.out.println();
        System.out.println(feedback);
    }
}