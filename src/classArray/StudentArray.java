package classArray;

import java.util.Scanner;

public class StudentArray {
    public static void main(String[] args) {
        // Initialize scanner
        Scanner scanner = new Scanner(System.in);

        boolean exit = false;

        // Start the loop for user interaction
        while (!exit) {
            // Ask the user if they want to print or sort the list
            System.out.println("Do you want to print or sort the list? (print/sort/exit)");
            String choice = scanner.nextLine().toLowerCase();
            System.out.println();

            switch (choice) {
                case "print":
                    // Print the unsorted list
                    System.out.println("Unsorted list:");
                    Student[] studentArray = getStudentArray();
                    for (Student student : studentArray) {
                        System.out.println(student);
                    }
                    System.out.println();
                    break;
                case "sort":
                    boolean validSortChoice = false;
                    while (!validSortChoice) {
                        // Ask the user if they want to sort by name or roll number
                        System.out.println("Do you want to sort by name or roll number? (name/roll)");
                        String sortBy = scanner.nextLine().toLowerCase();
                        System.out.println();

                        // Sorting functionality
                        if (sortBy.equals("name")) {
                            // Call insertion sort by name
                            studentArray = getStudentArray(); // Retrieve unsorted list
                            NameComparator.insertionSort(studentArray);

                            // Print sorted list
                            System.out.println("Sorted list by name:");
                            for (Student student : studentArray) {
                                System.out.println(student);
                            }
                            validSortChoice = true;
                        } else if (sortBy.equals("roll")) {
                            // Call bubble sort by roll number
                            studentArray = getStudentArray(); // Retrieve unsorted list
                            RollNoComparitor.bubbleSort(studentArray);

                            // Print sorted list
                            System.out.println("Sorted list by roll number:");
                            for (Student student : studentArray) {
                                System.out.println(student);
                            }
                            validSortChoice = true;
                        } else {
                            System.out.println("Invalid choice. Please enter either 'name' or 'roll'.");
                        }
                    }
                    System.out.println();
                    break;
                case "exit":
                    // Exit the loop
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please enter either 'print', 'sort', or 'exit'.");
            }
        }

        // Close the scanner
        scanner.close();
    }

    // Helper method to get an array of students
    private static Student[] getStudentArray() {
        return new Student[]{
            new Student(109, "Luna Lovegood", "123 Main St"),
            new Student(107, "Hermione Granger", "456 Elm St"),
            new Student(106, "Frodo Baggins", "789 Oak St"),
            new Student(105, "Indiana Jones", "321 Pine St"),
            new Student(101, "Sherlock Holmes", "654 Maple St"),
            new Student(104, "Elizabeth Bennet", "987 Cedar St"),
            new Student(103, "Atticus Finch", "654 Birch St"),
            new Student(106, "Jane Eyre", "123 Spruce St"),
            new Student(102, "Percy Jackson", "456 Cherry St"),
            new Student(110, "Bilbo Baggins", "789 Walnut St")
        };
    }
}
