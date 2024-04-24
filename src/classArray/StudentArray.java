package classArray;

import java.util.ArrayList;
import java.util.Scanner;

public class StudentArray {
    public static void main(String[] args) {
        // Initialize arrayList and scanner
        ArrayList<Student> studentList = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        // Populate the list with student objects
        studentList.add(new Student(109, "Luna Lovegood", "123 Main St"));
        studentList.add(new Student(107, "Hermione Granger", "456 Elm St"));
        studentList.add(new Student(106, "Frodo Baggins", "789 Oak St"));
        studentList.add(new Student(105, "Indiana Jones", "321 Pine St"));
        studentList.add(new Student(101, "Sherlock Holmes", "654 Maple St"));
        studentList.add(new Student(104, "Elizabeth Bennet", "987 Cedar St"));
        studentList.add(new Student(103, "Atticus Finch", "654 Birch St"));
        studentList.add(new Student(106, "Jane Eyre", "123 Spruce St"));
        studentList.add(new Student(102, "Percy Jackson", "456 Cherry St"));
        studentList.add(new Student(110, "Bilbo Baggins", "789 Walnut St"));

        boolean exit = false;

        // Start the loop for user interaction
        while (!exit) {
            // Ask the user if they want to print or sort the list        	
            System.out.println("Do you want to print or sort the list? (print/sort/exit)");
            String choice = scanner.nextLine().toLowerCase();
            System.out.println();

            // Process user choice
            switch (choice) {
                case "print":
                    // Print the list
                    for (Student student : studentList) {
                        System.out.println(student);
                    }
                    System.out.println();
                    break;
                case "sort":
                    // Sort the list (You will implement your own sorting method here)
                    // This is where you will implement your own sorting algorithm
                    System.out.println("You chose to sort the list. Implement your sorting algorithm here.");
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
    }
}
