import java.util.Scanner;

public class StudentResult {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();
        int total = 0;
        for (int i = 1; i <= n; i++) {
            int marks;
            while (true) {
                System.out.print("Enter marks of subject " + i + " (0-100): ");
                marks = sc.nextInt();
                if (marks >= 0 && marks <= 100) {
                    break;
                } else {
                    System.out.println("Invalid input! Please enter marks between 0 and 100.");
                }
            }
            total += marks;
        }
        double avg = (double) total / n;
        String grade;
        if (avg >= 90) grade = "A+";
        else if (avg >= 80) grade = "A";
        else if (avg >= 70) grade = "B";
        else if (avg >= 60) grade = "C";
        else if (avg >= 50) grade = "D";
        else grade = "F";
        System.out.println("Total Marks: " + total);
        System.out.println("Average Percentage: " + avg);
        System.out.println("Grade: " + grade);
    }
}
