import java.util.Scanner;

/**
 * RefactorGrades: In-Class Refactoring Activity
 *
 * This program works but ALL the code is crammed into main.
 * Your job: extract methods to make it modular and readable.
 *
 * Step 1: Extract printSeparator(), a void method with no parameters
 * Step 2: Extract calculateAverage(int[] grades), which returns a double
 * Step 3: Extract findMax(int[] grades), which returns an int
 * Step 4: Extract findMin(int[] grades), which returns an int
 * Step 5: Extract printGrades(String[] names, int[] grades), a void method with array parameters
 * Step 6: Extract searchStudent(String[] names, String target), which returns an int index
 *
 * After refactoring, main should read like a high-level summary.
 * Run MethodsTest.java to verify your methods work correctly.
 */
public class RefactorGrades {

    // TODO: Move your extracted methods here (above or below main)

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] studentNames = {"Alice", "Bob", "Charlie", "Diana", "Eve"};
        int[] grades = {85, 92, 78, 95, 88};

        // --- Print separator ---
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        // --- Print all grades ---
        System.out.println("Student Grades:");
        for (int i = 0; i < studentNames.length; i++) {
            System.out.println(studentNames[i] + ": " + grades[i]);
        }

        // --- Print separator ---
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        // --- Calculate average ---
        int total = 0;
        for (int i = 0; i < grades.length; i++) {
            total = total + grades[i];
        }
        double average = (double) total / grades.length;
        System.out.println("Average: " + average);

        // --- Find highest grade ---
        int highest = grades[0];
        for (int i = 1; i < grades.length; i++) {
            if (grades[i] > highest) {
                highest = grades[i];
            }
        }
        System.out.println("Highest: " + highest);

        // --- Find lowest grade ---
        int lowest = grades[0];
        for (int i = 1; i < grades.length; i++) {
            if (grades[i] < lowest) {
                lowest = grades[i];
            }
        }
        System.out.println("Lowest: " + lowest);

        // --- Print separator ---
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");

        // --- Search for a student ---
        System.out.print("Enter student name to search: ");
        String searchName = input.nextLine();
        int foundIndex = -1;
        for (int i = 0; foundIndex == -1 && i < studentNames.length; i++) {
            if (studentNames[i].equalsIgnoreCase(searchName)) {
                foundIndex = i;
            }
        }

        if (foundIndex != -1) {
            System.out.println(searchName + "'s grade: " + grades[foundIndex]);
        } else {
            System.out.println("Student '" + searchName + "' not found.");
        }
    }

    // === YOUR EXTRACTED METHODS GO HERE ===

    /**
     * Print a line of 40 '~' characters.
     */
    public static void printSeparator() {
        // TODO: Move the separator logic here
    }

    /**
     * Return the average of the grades array as a double.
     */
    public static double calculateAverage(int[] grades) {
        // TODO: Move the average calculation here
        return 0.0;
    }

    /**
     * Return the maximum value in the array.
     */
    public static int findMax(int[] arr) {
        // TODO: Move the find-highest logic here
        return 0;
    }

    /**
     * Return the minimum value in the array.
     */
    public static int findMin(int[] arr) {
        // TODO: Move the find-lowest logic here
        return 0;
    }

    /**
     * Print each student name and grade on a separate line.
     */
    public static void printGrades(String[] names, int[] grades) {
        // TODO: Move the grade printing logic here
    }

    /**
     * Search for a student name (case-insensitive).
     * Return the index if found, or -1 if not found.
     */
    public static int searchStudent(String[] names, String target) {
        // TODO: Move the search logic here
        return -1;
    }
}
