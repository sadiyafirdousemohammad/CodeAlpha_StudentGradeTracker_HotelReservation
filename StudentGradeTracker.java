import java.util.Scanner;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();
        sc.nextLine();

        if (n <= 0) {
            System.out.println("Number of students must be greater than 0.");
            sc.close();
            return;
        }

        String[] names = new String[n];
        double[] marks = new double[n];

        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;

        String highestStudent = "";
        String lowestStudent = "";

        for (int i = 0; i < n; i++) {
            System.out.print("Enter student " + (i + 1) + " name: ");
            names[i] = sc.nextLine();

            System.out.print("Enter marks for " + names[i] + " (0-100): ");
            marks[i] = sc.nextDouble();
            sc.nextLine();

            while (marks[i] < 0 || marks[i] > 100) {
                System.out.print(
                    "Invalid marks. Enter marks between 0 and 100: "
                );
                marks[i] = sc.nextDouble();
                sc.nextLine();
            }

            total += marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
                highestStudent = names[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
                lowestStudent = names[i];
            }
        }

        double average = total / n;

        System.out.println("\n===== STUDENT GRADE REPORT =====");

        for (int i = 0; i < n; i++) {
            System.out.printf(
                "%-20s %.2f%n",
                names[i],
                marks[i]
            );
        }

        System.out.printf("Average Score : %.2f%n", average);
        System.out.printf(
            "Highest Score : %.2f (%s)%n",
            highest,
            highestStudent
        );

        System.out.printf(
            "Lowest Score  : %.2f (%s)%n",
            lowest,
            lowestStudent
        );

        sc.close();
    }
}