import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentRecords records = new StudentRecords();
        Scanner scanner = new Scanner(System.in);

        loadStudentsFromCSV("students-details.csv", records);

        while (true) {
            System.out.println("\nMain Menu:");
            System.out.println("1. Search Student");
            System.out.println("2. Add New Student");
            System.out.println("3. Show Students in an Academic Level");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    searchStudent(records, scanner);
                    break;

                case 2:
                    addNewStudent(records, scanner);
                    break;

                case 3:
                    showStudentsByAcademicLevel(records, scanner);
                    break;

                case 4:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void loadStudentsFromCSV(String filePath, StudentRecords records) {
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            int lineNumber = 0;

            while ((line = br.readLine()) != null) {
                lineNumber++;
                if (lineNumber == 1) continue; // Skip header

                String[] fields = line.split(",");
                if (fields.length != 5) {
                    System.err.println("Invalid row at line " + lineNumber + ": " + line);
                    continue;
                }

                String id = fields[0].trim();
                String lastName = fields[1].trim();
                String firstName = fields[2].trim();
                String academicLevel = fields[4].trim();

                Student student = new Student(id, firstName, lastName, academicLevel);
                records.addStudent(student);
            }
            System.out.println("Students loaded successfully from file.");
        } catch (IOException e) {
            System.err.println("Error reading the CSV file: " + e.getMessage());
        }
    }

    private static void searchStudent(StudentRecords records, Scanner scanner) {
        System.out.println("Enter search criteria (ID, Last Name, or Level):");
        String criteria = scanner.nextLine();

        if (criteria.equalsIgnoreCase("ID")) {
            System.out.print("Enter Student ID: ");
            String id = scanner.nextLine();
            Student student = records.searchById(id);
            if (student != null) {
                System.out.println("Student Found: " + student);
                handleStudentActions(student, records, scanner);
            } else {
                System.out.println("Student not found.");
            }

        } else if (criteria.equalsIgnoreCase("Last Name")) {
            System.out.print("Enter Last Name: ");
            String lastName = scanner.nextLine();
            List<Student> students = records.searchByLastName(lastName);
            if (!students.isEmpty()) {
                for (Student s : students) System.out.println(s);
                System.out.print("Enter the ID of the student to manage: ");
                String id = scanner.nextLine();
                Student student = records.searchById(id);
                if (student != null) handleStudentActions(student, records, scanner);
                else System.out.println("Invalid ID.");
            } else {
                System.out.println("No students found.");
            }

        } else if (criteria.equalsIgnoreCase("Level")) {
            System.out.print("Enter Academic Level: ");
            String level = scanner.nextLine();
            List<Student> students = records.searchByAcademicLevel(level);
            if (!students.isEmpty()) {
                for (Student s : students) System.out.println(s);
                System.out.print("Enter the ID of the student to manage: ");
                String id = scanner.nextLine();
                Student student = records.searchById(id);
                if (student != null) handleStudentActions(student, records, scanner);
                else System.out.println("Invalid ID.");
            } else {
                System.out.println("No students found.");
            }
        } else {
            System.out.println("Invalid search criteria.");
        }
    }

    private static void handleStudentActions(Student student, StudentRecords records, Scanner scanner) {
        while (true) {
            System.out.println("\n1. Edit Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Return to Main Menu");
            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("New First Name (leave blank to keep " + student.getFirstName() + "): ");
                    String firstName = scanner.nextLine();
                    if (!firstName.isEmpty()) student.setFirstName(firstName);

                    System.out.print("New Last Name (leave blank to keep " + student.getLastName() + "): ");
                    String lastName = scanner.nextLine();
                    if (!lastName.isEmpty()) student.setLastName(lastName);

                    System.out.print("New Academic Level (leave blank to keep " + student.getAcademicLevel() + "): ");
                    String level = scanner.nextLine();
                    if (!level.isEmpty()) student.setAcademicLevel(level);

                    System.out.println("Student updated: " + student);
                    break;

                case 2:
                    records.deleteStudent(student.getStudentId());
                    System.out.println("Student deleted.");
                    return;

                case 3:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void addNewStudent(StudentRecords records, Scanner scanner) {
        System.out.print("ID: ");
        String id = scanner.nextLine();
        System.out.print("First Name: ");
        String firstName = scanner.nextLine();
    }
    private static void showStudentsByAcademicLevel(StudentRecords records, Scanner scanner) {
        System.out.print("Enter Academic Level (e.g., FR, SO, JR, SR): ");
        String academicLevel = scanner.nextLine();

        // Fetch students by academic level
        List<Student> students = records.searchByAcademicLevel(academicLevel);

        if (students.isEmpty()) {
            System.out.println("No students found at academic level: " + academicLevel);
        } else {
            System.out.println("Students at academic level " + academicLevel + ":");
            for (Student student : students) {
                System.out.println(student);
            }
        }
    }

}

