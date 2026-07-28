import java.util.ArrayList;
import java.util.Scanner;

public class Main {


    static double[] cutoffs = {90, 80, 70, 60, 0};
    static String[] letters = {"A", "B", "C", "D", "F"};


    public static String letterFor(double grade) {
        for (int i = 0; i < cutoffs.length; i++) {
            if (grade >= cutoffs[i]) {
                return letters[i];
            }
        }
        return "F";
    }

    public static void main(String[] args) {

        ArrayList<Student> roster = new ArrayList<>();

        try (Scanner sc = new Scanner(System.in)) {

            int choice;

            while (true) {

                System.out.println("\n========== GRADE TRACKER ==========");
                System.out.println("1. Add Student");
                System.out.println("2. View Students");
                System.out.println("3. Class Average");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");

                while (!sc.hasNextInt()) {
                    System.out.print("Invalid input. Enter a number: ");
                    sc.next();
                }

                choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter student name: ");
                        String name = sc.next();

                        System.out.print("Enter grade: ");
                        double grade = sc.nextDouble();

                        roster.add(new Student(name, grade));

                        System.out.println("Student has been added successfully!");

                        break;

                    case 2:

                        if (roster.isEmpty()) {
                            System.out.println("No students found.");
                        } else {

                            System.out.println("\n Student List ");

                            int number = 1;

                            for (Student s : roster) {

                                System.out.println(number + ". " +
                                        s.name + " - " +
                                        s.grade + " (" +
                                        letterFor(s.grade) + ")");

                                number++;
                            }
                        }

                        break;

                    case 3:

                        if (roster.isEmpty()) {

                            System.out.println("No students is available.");

                        } else {

                            double total = 0;

                            for (Student s : roster) {
                                total += s.grade;
                            }

                            double average = total / roster.size();

                            System.out.printf("The class Average: %.2f%n", average);
                        }

                        break;

                    case 4:

                        System.out.println("Thank you for using Grade Tracker!");
                        return;

                    default:

                        System.out.println("Invalid choice.");
                }
            }
        }
    }
}


class Student {

    String name;
    double grade;

    Student(String name, double grade) {
        this.name = name;
        this.grade = grade;
    }
}