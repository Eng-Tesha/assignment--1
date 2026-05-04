import java.util.Scanner;

public class GradeTracker {

    // ── Constants
    static final int MAX_STUDENTS = 10;
    static final int MIN_STUDENTS = 1;
    static final double PASS_THRESHOLD = 50.0;

    // ── Entry point
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Read number of students
        System.out.printf("Enter number of students (%d-%d): ", MIN_STUDENTS, MAX_STUDENTS);
        int numStudents = scanner.nextInt();

        // Read each student's score
        double[] scores = new double[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.printf("Enter score for Student %d: ", i + 1);
            scores[i] = scanner.nextDouble();
        }

        scanner.close();

        // Compute statistics
        double total = computeTotal(scores);
        double average = total / numStudents; // double division
        int highest = (int) findHighest(scores); // type cast: double → int
        int lowest = (int) findLowest(scores); // type cast: double → int
        int passing = countPassing(scores);

        // Print report
        printReport(scores, average, highest, lowest, passing, numStudents);
    }

    static char letterGrade(double score) {
        if (score >= 90)
            return 'A';
        else if (score >= 80)
            return 'B';
        else if (score >= 70)
            return 'C';
        else if (score >= 60)
            return 'D';
        else
            return 'F';
    }

    static String passStatus(double score) {
        if (score >= PASS_THRESHOLD) {
            return "Pass";
        } else {
            return "FAIL";
        }
    }

    // STATISTICAL METHODS

    static double computeTotal(double[] scores) {
        double sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum = sum + scores[i];
        }
        return sum;
    }

    static double findHighest(double[] scores) {
        double max = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > max) {
                max = scores[i];
            }
        }
        return max;
    }

    static double findLowest(double[] scores) {
        double min = scores[0];
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] < min) {
                min = scores[i];
            }
        }
        return min;
    }

    static int countPassing(double[] scores) {
        int count = 0;
        for (int i = 0; i < scores.length; i++) {
            if (scores[i] >= PASS_THRESHOLD) {
                count = count + 1;
            }
        }
        return count;
    }

    // REPORT METHOD

    static void printReport(double[] scores, double average,
            int highest, int lowest,
            int passing, int total) {

        String divider = "============================================";
        String subline = "--------------------------------------------";

        // Header
        System.out.println();
        System.out.println(divider);
        System.out.println("          CS 234 — GRADE REPORT");
        System.out.println(divider);

        // Column headings
        System.out.printf("%-12s %7s  %7s  %7s%n",
                "Student", "Score", "Grade", "Status");
        System.out.println(subline);

        // Per-student rows
        for (int i = 0; i < scores.length; i++) {
            char grade = letterGrade(scores[i]);
            String status = passStatus(scores[i]);

            // (int) cast strips the decimal for clean integer display
            System.out.printf("%-12s %5d  %7c  %8s%n",
                    "Student " + (i + 1),
                    (int) scores[i],
                    grade,
                    status);
        }

        // Statistics
        System.out.println(divider);
        System.out.printf("%-16s:  %.2f%n", "Class Average", average);
        System.out.printf("%-16s:  %d%n", "Highest Score", highest);
        System.out.printf("%-16s:  %d%n", "Lowest Score", lowest);
        System.out.printf("%-16s:  %d / %d%n", "Students Passing", passing, total);
        System.out.println(divider);
    }
}
