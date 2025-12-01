import java.util.Scanner;

// Custom Exception
class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String msg) {
        super(msg);
    }
}

// Loader class for multithreading
class Loader implements Runnable {
    public void run() {
        try {
            System.out.print("Loading");
            for (int i = 0; i < 5; i++) {
                Thread.sleep(300);
                System.out.print(".");
            }
            System.out.println();
        } catch (Exception e) {
            System.out.println("Loading interrupted.");
        }
    }
}

// Student class
class Student {
    private Integer rollNo;
    private String name;
    private String email;
    private String course;
    private Double marks;
    private char grade;

    public Student(Integer rollNo, String name, String email, String course, Double marks) {
        this.rollNo = rollNo;  // autoboxing
        this.name = name;
        this.email = email;
        this.course = course;
        this.marks = marks;    // autoboxing
        calculateGrade();
    }

    private void calculateGrade() {
        if (marks >= 90) grade = 'A';
        else if (marks >= 75) grade = 'B';
        else if (marks >= 50) grade = 'C';
        else grade = 'D';
    }

    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
    }
}

// Manager Class
class StudentManager {
    public Student addStudent(Integer roll, String name, String email, String course, Double marks)
            throws StudentNotFoundException {

        if (name.isEmpty() || email.isEmpty() || course.isEmpty()) {
            throw new StudentNotFoundException("Empty fields are not allowed.");
        }

        if (marks < 0 || marks > 100) {
            throw new StudentNotFoundException("Invalid marks entered.");
        }

        return new Student(roll, name, email, course, marks);
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager sm = new StudentManager();
        Student s = null;

        try {
            System.out.print("Enter Roll No (Integer): ");
            Integer roll = sc.nextInt();    // wrapper class
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Email: ");
            String email = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            Double marks = sc.nextDouble(); // wrapper class

            // Start loading thread
            Thread t = new Thread(new Loader());
            t.start();
            t.join();

            s = sm.addStudent(roll, name, email, course, marks);

        } catch (StudentNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid input! Please enter correct data.");
        } finally {
            System.out.println();
        }

        if (s != null) {
            s.display();
        }

        System.out.println("\nProgram execution completed.");
    }
}
