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
        System.out.print("Enter student name:  studentGradeTracker.txt:16  studentGradeTracker.instructions.java:16 - StudentGradeTracker.java:16");
        String name = scanner.nextLine();
        
        double grade = 0;
        boolean validGrade = false;
        
        while (!validGrade) {
            System.out.print("Enter grade for  studentGradeTracker.txt:23  studentGradeTracker.instructions.java:23 - StudentGradeTracker.java:23" + name + " (0-100): ");
            try {
                grade = Double.parseDouble(scanner.nextLine());
                if (grade >= 0 && grade <= 100) {
                    validGrade = true;
                } else {
                    System.out.println("Grade must be between 0 and 100. Please try again.  studentGradeTracker.txt:29  studentGradeTracker.instructions.java:29 - StudentGradeTracker.java:29");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.  studentGradeTracker.txt:32  studentGradeTracker.instructions.java:32 - StudentGradeTracker.java:32");
            }
        }
        
        studentNames.add(name);
        studentGrades.add(grade);
        System.out.println("Student added successfully!\n  studentGradeTracker.txt:38  studentGradeTracker.instructions.java:38 - StudentGradeTracker.java:38");
    }

    public void displayAllStudents() {
        if (studentNames.isEmpty()) {
            System.out.println("No students in the system.\n  studentGradeTracker.txt:43  studentGradeTracker.instructions.java:43 - StudentGradeTracker.java:43");
            return;
        }
        
        System.out.println("\n=== STUDENT LIST ===  studentGradeTracker.txt:47  studentGradeTracker.instructions.java:47 - StudentGradeTracker.java:47");
        System.out.printf("%-20s %s\n", "Name", "Grade");
        System.out.println("");
        
        for (int i = 0; i < studentNames.size(); i++) {
            System.out.printf("%-20s %.2f\n", studentNames.get(i), studentGrades.get(i));
        }
        System.out.println();
    }

    public void calculateStatistics() {
        if (studentGrades.isEmpty()) {
            System.out.println("No grades to calculate statistics.\n  studentGradeTracker.txt:59  studentGradeTracker.instructions.java:59 - StudentGradeTracker.java:59");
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
        
        System.out.println("\n=== GRADE STATISTICS ===  studentGradeTracker.txt:87  studentGradeTracker.instructions.java:87 - StudentGradeTracker.java:87");
        System.out.printf("Average Score: %.2f\n", average);
        System.out.printf("Highest Score: %.2f (%s)\n", highest, highestStudent);
        System.out.printf("Lowest Score: %.2f (%s)\n", lowest, lowestStudent);
        System.out.println("Total Students:  studentGradeTracker.txt:91  studentGradeTracker.instructions.java:91 - StudentGradeTracker.java:91" + studentGrades.size());
        System.out.println();
    }

    public void searchStudent() {
        if (studentNames.isEmpty()) {
            System.out.println("No students in the system.\n  studentGradeTracker.txt:97  studentGradeTracker.instructions.java:97 - StudentGradeTracker.java:97");
            return;
        }
        
        System.out.print("Enter student name to search:  studentGradeTracker.txt:101  studentGradeTracker.instructions.java:101 - StudentGradeTracker.java:101");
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
            System.out.println("Student not found.\n  studentGradeTracker.txt:115  studentGradeTracker.instructions.java:115 - StudentGradeTracker.java:115");
        }
    }

    public void updateGrade() {
        if (studentNames.isEmpty()) {
            System.out.println("No students in the system.\n  studentGradeTracker.txt:121  studentGradeTracker.instructions.java:121 - StudentGradeTracker.java:121");
            return;
        }
        
        System.out.print("Enter student name to update grade:  studentGradeTracker.txt:125  studentGradeTracker.instructions.java:125 - StudentGradeTracker.java:125");
        String searchName = scanner.nextLine();
        
        for (int i = 0; i < studentNames.size(); i++) {
            if (studentNames.get(i).equalsIgnoreCase(searchName)) {
                System.out.printf("Current grade for %s: %.2f\n", 
                    studentNames.get(i), studentGrades.get(i));
                
                double newGrade = 0;
                boolean validGrade = false;
                
                while (!validGrade) {
                    System.out.print("Enter new grade (0100):  studentGradeTracker.txt:137  studentGradeTracker.instructions.java:137 - StudentGradeTracker.java:137");
                    try {
                        newGrade = Double.parseDouble(scanner.nextLine());
                        if (newGrade >= 0 && newGrade <= 100) {
                            validGrade = true;
                        } else {
                            System.out.println("Grade must be between 0 and 100. Please try again.  studentGradeTracker.txt:143  studentGradeTracker.instructions.java:143 - StudentGradeTracker.java:143");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid input. Please enter a number.  studentGradeTracker.txt:146  studentGradeTracker.instructions.java:146 - StudentGradeTracker.java:146");
                    }
                }
                
                studentGrades.set(i, newGrade);
                System.out.println("Grade updated successfully!\n  studentGradeTracker.txt:151  studentGradeTracker.instructions.java:151 - StudentGradeTracker.java:151");
                return;
            }
        }
        
        System.out.println("Student not found.\n  studentGradeTracker.txt:156  studentGradeTracker.instructions.java:156 - StudentGradeTracker.java:156");
    }

    public void deleteStudent() {
        if (studentNames.isEmpty()) {
            System.out.println("No students in the system.\n  studentGradeTracker.txt:161  studentGradeTracker.instructions.java:161 - StudentGradeTracker.java:161");
            return;
        }
        
        System.out.print("Enter student name to delete:  studentGradeTracker.txt:165  studentGradeTracker.instructions.java:165 - StudentGradeTracker.java:165");
        String searchName = scanner.nextLine();
        
        for (int i = 0; i < studentNames.size(); i++) {
            if (studentNames.get(i).equalsIgnoreCase(searchName)) {
                studentNames.remove(i);
                studentGrades.remove(i);
                System.out.println("Student deleted successfully!\n  studentGradeTracker.txt:172  studentGradeTracker.instructions.java:172 - StudentGradeTracker.java:172");
                return;
            }
        }
        
        System.out.println("Student not found.\n  studentGradeTracker.txt:177  studentGradeTracker.instructions.java:177 - StudentGradeTracker.java:177");
    }

    public void displayMenu() {
        System.out.println("=== STUDENT GRADE TRACKER ===  studentGradeTracker.txt:181  studentGradeTracker.instructions.java:181 - StudentGradeTracker.java:181");
        System.out.println("1. Add Student  studentGradeTracker.txt:182  studentGradeTracker.instructions.java:182 - StudentGradeTracker.java:182");
        System.out.println("2. Display All Students  studentGradeTracker.txt:183  studentGradeTracker.instructions.java:183 - StudentGradeTracker.java:183");
        System.out.println("3. View Statistics  studentGradeTracker.txt:184  studentGradeTracker.instructions.java:184 - StudentGradeTracker.java:184");
        System.out.println("4. Search Student  studentGradeTracker.txt:185  studentGradeTracker.instructions.java:185 - StudentGradeTracker.java:185");
        System.out.println("5. Update Grade  studentGradeTracker.txt:186  studentGradeTracker.instructions.java:186 - StudentGradeTracker.java:186");
        System.out.println("6. Delete Student  studentGradeTracker.txt:187  studentGradeTracker.instructions.java:187 - StudentGradeTracker.java:187");
        System.out.println("7. Exit  studentGradeTracker.txt:188  studentGradeTracker.instructions.java:188 - StudentGradeTracker.java:188");
        System.out.print("Enter your choice (17):  studentGradeTracker.txt:189  studentGradeTracker.instructions.java:189 - StudentGradeTracker.java:189");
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
                        System.out.println("Thank you for using Student Grade Tracker. Goodbye!  studentGradeTracker.txt:221  studentGradeTracker.instructions.java:221 - StudentGradeTracker.java:221");
                        break;
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 7.\n  studentGradeTracker.txt:224  studentGradeTracker.instructions.java:224 - StudentGradeTracker.java:224");
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.\n  studentGradeTracker.txt:227  studentGradeTracker.instructions.java:227 - StudentGradeTracker.java:227");
            }
        }
        
        scanner.close();
    }

    public static void main(String[] args) {
        StudentGradeTracker tracker = new StudentGradeTracker();
        tracker.run();
    }
}1