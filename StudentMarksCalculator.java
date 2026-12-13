
import java.util.Scanner;

public class StudentMarksCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== STUDENT MARKS CALCULATOR =====");

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.println("Enter marks for five subjects (0-100):");

        System.out.print("Maths: ");
        int maths = sc.nextInt();

        System.out.print("Physics: ");
        int physics = sc.nextInt();

        System.out.print("Chemistry: ");
        int chemistry = sc.nextInt();

        System.out.print("English: ");
        int english = sc.nextInt();

        System.out.print("Hindi: ");
        int hindi = sc.nextInt();

        // Validate marks
        if (maths < 0 || maths > 100 ||
            physics < 0 || physics > 100 ||
            chemistry < 0 || chemistry > 100 ||
            english < 0 || english > 100 ||
            hindi < 0 || hindi > 100) {

            System.out.println("Invalid marks! Enter marks between 0 and 100.");
        }
        else {

            int total = maths + physics + chemistry + english + hindi;

            double percentage = total / 5.0;

            char grade;

            if (percentage >= 90) {
                grade = 'A';
            }
            else if (percentage >= 75) {
                grade = 'B';
            }
            else if (percentage >= 65) {
                grade = 'C';
            }
            else if (percentage >= 45) {
                grade = 'D';
            }
            else {
                grade = 'F';
            }

            System.out.println("\n========== REPORT CARD ==========");

            System.out.println("Student Name: " + name);
            System.out.println("Maths: " + maths);
            System.out.println("Physics: " + physics);
            System.out.println("Chemistry: " + chemistry);
            System.out.println("English: " + english);
            System.out.println("Hindi: " + hindi);

            System.out.println("---------------------------------");
            System.out.println("Total Marks: " + total + "/500");
            System.out.println("Percentage: " + percentage + "%");
            System.out.println("Grade: " + grade);

            System.out.println("=================================");
        }

        sc.close();
    }
}
