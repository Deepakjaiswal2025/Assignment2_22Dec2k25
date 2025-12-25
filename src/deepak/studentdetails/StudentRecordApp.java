package deepak.studentdetails;
import java.util.*;
import java.util.regex.Pattern;

// Student class
class Student {
    int rollNo;
    String name;
    String email;

    Student(int rollNo, String name, String email) {
        this.rollNo = rollNo;
        this.name = name;
        this.email = email;
    }

    public String toString() {
        return "Roll No: " + rollNo + ", Name: " + name + ", Email: " + email;
    }
}

// Interface for student operations
interface StudentOperations {
    void addStudent(Student s);
    void displayStudents();
    void removeStudent(int rollNo);
    void searchStudent(int rollNo);
}

// Implementation class
class StudentManager implements StudentOperations {

    // Using List, ArrayList, and Vector
    List<Student> studentList = new ArrayList<>();
    Vector<Student> studentVector = new Vector<>();

    // REGEX validation
    private boolean validateName(String name) {
        return Pattern.matches("[A-Za-z ]{3,}", name);
    }

    private boolean validateEmail(String email) {
        return Pattern.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}", email);
    }

    // Add student
    public void addStudent(Student s) {
        studentList.add(s);
        studentVector.add(s);
        System.out.println("Student added successfully!");
    }

    // Display students
    public void displayStudents() {
        if (studentList.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student s : studentList) {
            System.out.println(s);
        }
    }

    // Remove student
    public void removeStudent(int rollNo) {
        Iterator<Student> it = studentList.iterator();
        boolean found = false;

        while (it.hasNext()) {
            Student s = it.next();
            if (s.rollNo == rollNo) {
                it.remove();
                studentVector.remove(s);
                found = true;
                System.out.println("Student removed successfully.");
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Search student
    public void searchStudent(int rollNo) {
        for (Student s : studentList) {
            if (s.rollNo == rollNo) {
                System.out.println("Student Found: " + s);
                return;
            }
        }
        System.out.println("Student not found!");
    }

    // Validate input before creating student
    public Student createStudent(int roll, String name, String email) throws Exception {
        if (!validateName(name)) {
            throw new Exception("Invalid Name!");
        }
        if (!validateEmail(email)) {
            throw new Exception("Invalid Email!");
        }
        return new Student(roll, name, email);
    }
}

// Main class
public class StudentRecordApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int choice;

        try {
            do {
                System.out.println("\n--- Student Record Management ---");
                System.out.println("1. Add Student");
                System.out.println("2. Display All Students");
                System.out.println("3. Remove Student by Roll No");
                System.out.println("4. Search Student by Roll No");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");

                choice = sc.nextInt();
                sc.nextLine(); // clear buffer

                switch (choice) {

                    case 1:
                        System.out.print("Enter Roll No: ");
                        int roll = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter Email: ");
                        String email = sc.nextLine();

                        Student s = manager.createStudent(roll, name, email);
                        manager.addStudent(s);
                        break;

                    case 2:
                        manager.displayStudents();
                        break;

                    case 3:
                        System.out.print("Enter Roll No to remove: ");
                        int r1 = sc.nextInt();
                        manager.removeStudent(r1);
                        break;

                    case 4:
                        System.out.print("Enter Roll No to search: ");
                        int r2 = sc.nextInt();
                        manager.searchStudent(r2);
                        break;

                    case 5:
                        System.out.println("Program exited.");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}


