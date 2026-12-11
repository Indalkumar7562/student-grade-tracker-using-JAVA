import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {
    private ArrayList<String> studentNames;
    private ArrayList<Double> studentGrades;
    private Scanner scanner;

    public StudentGradeTracker() {
        studentNames = new ArrayList<>();
        studentGrades = new ArrayList<>();
        scanner = new Scanner(System.in);
    }

    public void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        
        double grade = 0;
        boolean validGrade = false;
        
        while (!validGrade) {
            System.out.print("Enter grade for " + name + " (0-100): ");
            try {
                grade = Double.parseDouble(scanner.nextLine());
                if (grade >= 0 && grade <= 100) {
                    validGrade = true;
                } else {
                    System.out.println("Grade must be between 0 and 100. Please try again.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
        
        studentNames.add(name);
        studentGrades.add(grade);
        System.out.println("Student added successfully!\n");
    }

    public void displayAllStudents() {
        if (studentNames.isEmpty()) {
            System.out.println("No students in the system.\n");
            return;
        }
        
        System.out.println("\n=== STUDENT LIST ===");
        System.out.printf("%-20s %s\n", "Name", "Grade");
        System.out.println("");
        
        for (int i = 0; i < studentNames.size(); i++) {
            System.out.printf("%-20s %.2f\n", studentNames.get(i), studentGrades.get(i));
        }
        System.out.println();
    }

    public void calculateStatistics() {
        if (studentGrades.isEmpty()) {
            System.out.println("No grades to calculate statistics.\n");
            return;
        }
        
        // Calculate average
        double sum = 0;
        double highest = studentGrades.get(0);
        double lowest = studentGrades.get(0);
        String highestStudent = studentNames.get(0);
        String lowestStudent = studentNames.get(0);
        
        for (int i = 0; i < studentGrades.size(); i++) {
            double grade = studentGrades.get(i);
            sum += grade;
            
            if (grade > highest) {
                highest = grade;
                highestStudent = studentNames.get(i);
            }
            
            if (grade < lowest) {
                lowest = grade;
                lowestStudent = studentNames.get(i);
            }
        }
        
        double average = sum / studentGrades.size();
        
        System.out.println("\n=== GRADE STATISTICS ===");
        System.out.printf("Average Score: %.2f\n", average);
        System.out.printf("Highest Score: %.2f (%s)\n", highest, highestStudent);
        System.out.printf("Lowest Score: %.2f (%s)\n", lowest, lowestStudent);
        System.out.println("Total Students: " + studentGrades.size());
        System.out.println();
    }

    public void searchStudent() {
        if (studentNames.isEmpty()) {
            System.out.println("No students in the system.\n");
            return;
        }
        
        System.out.print("Enter student name to search: ");
        String searchName = scanner.nextLine();
        
        boolean found = false;
        for (int i = 0; i < studentNames.size(); i++) {
            if (studentNames.get(i).equalsIgnoreCase(searchName)) {
                System.out.printf("Student: %s, Grade: %.2f\n\n", 
                    studentNames.get(i), studentGrades.get(i));
                found = true;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Student not found.\n");
        }
    }

    public void updateGrade() {
        if (studentNames.isEmpty()) {
            System.out.println("No students in the system.\n");
            return;
        }
        
        System.out.print("Enter student name to update grade: ");
        String searchName = scanner.nextLine();
        
        for (int i = 0; i < studentNames.size(); i++) {
            if (studentNames.get(i).equalsIgnoreCase(searchName)) {
                System.out.printf("Current grade for %s: %.2f\n", 
                    studentNames.get(i), studentGrades.get(i));
                
                double newGrade = 0;
                boolean validGrade = false;
                
                while (!validGrade) {
                    System.out.print("Enter new grade (0-100): ");
                    try {
                        newGrade = Double.parseDouble(scanner.nextLine());
                        if (newGrade >= 0 && newGrade <= 100) {
                            validGrade = true;
                        } else {
                            System.out.println("Grade must be between 0 and 100. Please try again.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a number.");
                    }
                }
                
                studentGrades.set(i, newGrade);
                System.out.println("Grade updated successfully!\n");
                return;
            }
        }
        
        System.out.println("Student not found.\n");
    }

    public void deleteStudent() {
        if (studentNames.isEmpty()) {
            System.out.println("No students in the system.\n");
            return;
        }
        
        System.out.print("Enter student name to delete: ");
        String searchName = scanner.nextLine();
        
        for (int i = 0; i < studentNames.size(); i++) {
            if (studentNames.get(i).equalsIgnoreCase(searchName)) {
                studentNames.remove(i);
                studentGrades.remove(i);
                System.out.println("Student deleted successfully!\n");
                return;
            }
        }
        
        System.out.println("Student not found.\n");
    }

    public void displayMenu() {
        System.out.println("=== STUDENT GRADE TRACKER ===");
        System.out.println("1. Add Student");
        System.out.println("2. Display All Students");
        System.out.println("3. View Statistics");
        System.out.println("4. Search Student");
        System.out.println("5. Update Grade");
        System.out.println("6. Delete Student");
        System.out.println("7. Exit");
        System.out.print("Enter your choice (1-7): ");
    }

    public void run() {
        int choice = 0;
        
        while (choice != 7) {
            displayMenu();
            
            try {
                choice = Integer.parseInt(scanner.nextLine());
                
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        displayAllStudents();
                        break;
                    case 3:
                        calculateStatistics();
                        break;
                    case 4:
                        searchStudent();
                        break;
                    case 5:
                        updateGrade();
                        break;
                    case 6:
                        deleteStudent();
                        break;
                    case 7:
                        System.out.println("Thank you for using Student Grade Tracker. Goodbye!");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 7.\n");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.\n");
            }
        }
        
        scanner.close();
    }

    public static void main(String[] args) {
        StudentGradeTracker tracker = new StudentGradeTracker();
        tracker.run();
    }
}