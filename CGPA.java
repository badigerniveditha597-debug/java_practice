import java.util.Scanner;

public class CGPA {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the number of subjects: ");
        int numSubjects = scanner.nextInt();

        double totalGradePoints = 0.0;
        double totalCredits = 0.0;

        for (int i = 1; i <= numSubjects; i++) {
            System.out.print("Enter the grade point for subject " + i + ": ");
            double gradePoint = scanner.nextDouble();
            System.out.print("Enter the credit hours for subject " + i + ": ");
            double creditHours = scanner.nextDouble();

            totalGradePoints += gradePoint * creditHours;
            totalCredits += creditHours;
        }

        double cgpa = totalGradePoints / totalCredits;
        System.out.printf("Your CGPA is: %.2f%n", cgpa);

        scanner.close();
    }
}