
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] names = new String[100];
        int[] rollNumbers = new int[100];
        int[] marks = new int[100];

        int count = 0;
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    if (count < 100) {
                        System.out.print("Enter Student Name: ");
                        names[count] = sc.next();

                        System.out.print("Enter Roll Number: ");
                        rollNumbers[count] = sc.nextInt();

                        System.out.print("Enter Marks: ");
                        marks[count] = sc.nextInt();

                        if (marks[count] >= 0 && marks[count] <= 100) {
                            count++;
                            System.out.println("Student Added Successfully!");
                        } else {
                            System.out.println("Invalid Marks! Enter 0-100.");
                        }
                    } else {
                        System.out.println("Student limit reached!");
                    }
                    break;

                case 2:
                    if (count == 0) {
                        System.out.println("No Students Found!");
                    } else {
                        System.out.println("\n--- Student Records ---");

                        for (int i = 0; i < count; i++) {
                            System.out.println("Name: " + names[i]);
                            System.out.println("Roll Number: " + rollNumbers[i]);
                            System.out.println("Marks: " + marks[i]);

                            if (marks[i] >= 80) {
                                System.out.println("Grade: A");
                            } else if (marks[i] >= 60) {
                                System.out.println("Grade: B");
                            } else if (marks[i] >= 40) {
                                System.out.println("Grade: C");
                            } else {
                                System.out.println("Grade: Fail");
                            }

                            System.out.println("-------------------");
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter Roll Number to Search: ");
                    int searchRoll = sc.nextInt();

                    boolean found = false;

                    for (int i = 0; i < count; i++) {
                        if (rollNumbers[i] == searchRoll) {
                            System.out.println("Student Found!");
                            System.out.println("Name: " + names[i]);
                            System.out.println("Marks: " + marks[i]);
                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Student Not Found!");
                    }
                    break;

                case 4:
                    System.out.println("Thank You! Exiting...");
                    break;

                default:
                    System.out.println("Invalid Choice! Try Again.");
            }

        } while (choice != 4);

        sc.close();
    }
}

