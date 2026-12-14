import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static final String FILE_NAME = "students.txt";
    public static void main(String[] args) {
        String prompt = """
            Choose one option:
            1. Show all student
            2. Add a student
            3. Delete a student
            4. Exit
        """;
        while (true) {
            System.out.println(prompt);
            int num = scanner.nextInt();
            if (num < 1 || num > 4) {
                continue;
            }
            if (num == 1) {
                //show all
                showAllStudents();
            } else if (num == 2) {
                //add student
                addStudent();
            } else if (num == 3) {
                //delete student
                deleteStudent();
            } else {
                System.out.println("Exit...");
                break;
            }
        }
        scanner.close();
    }

    private static void showAllStudents() {
        File file = new File("students.txt");
        if (!file.exists()) {
            System.out.println("No records found (file does not exist yet).\n");
            return;
        }

        try {
            Scanner fileScanner = new Scanner(file);
            boolean isEmpty = true;

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int score = Integer.parseInt(parts[2]);

                Student s = new Student(id, name, score);
                System.out.println(s);
                isEmpty = false;
            }
            fileScanner.close();

            if (isEmpty) {
                System.out.println("The list is empty.");
            }
            System.out.println();
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    private static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter student name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student score: ");
        int score = scanner.nextInt();
        scanner.nextLine();

        Student newStudent = new Student(id, name, score);

        try {
            FileWriter writer = new FileWriter("students.txt", true);
            writer.write(newStudent.toFileFormat() + "\n");
            writer.close();
            System.out.println("Student added!\n");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }

    private static void deleteStudent() {
        File file = new File("students.txt");
        if (!file.exists()) {
            System.out.println("Nothing to delete.\n");
            return;
        }

        System.out.print("Enter the ID of the student to delete: ");
        int deleteId = scanner.nextInt();
        scanner.nextLine();

        ArrayList<Student> students = new ArrayList<>();
        boolean found = false;

        try {
            Scanner fileScanner = new Scanner(file);
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                if (line.trim().isEmpty()) {
                    continue;
                }
                String[] parts = line.split(",");
                int id = Integer.parseInt(parts[0]);
                String name = parts[1];
                int score = Integer.parseInt(parts[2]);

                if (id == deleteId) {
                    found = true;
                } else {
                    students.add(new Student(id, name, score));
                }
            }
            fileScanner.close();
        } catch (Exception e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }

        if (!found) {
            System.out.println("Student with ID " + deleteId + " not found.\n");
            return;
        }

        try {
            FileWriter writer = new FileWriter("students.txt", false);
            for (Student s : students) {
                writer.write(s.toFileFormat() + "\n");
            }
            writer.close();
            System.out.println("Student deleted!\n");
        } catch (IOException e) {
            System.out.println("Error updating file: " + e.getMessage());
        }
    }
}