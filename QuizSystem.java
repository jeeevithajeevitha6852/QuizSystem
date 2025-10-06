import java.util.Scanner;

abstract class Citizen {
    abstract void std_details();
}

class Student extends Citizen {
    String name;
    int studentId;
    String institution;
    String course;

    Student(String name, int studentId, String institution, String course) {
        this.name = name;
        this.studentId = studentId;
        this.institution = institution;
        this.course = course;
    }

    void std_details() {
        System.out.println("\n--- Student Details ---");
        System.out.println("Student Name: " + name);
        System.out.println("Student ID: " + studentId);
        System.out.println("Institution Name: " + institution);
        System.out.println("Course Name: " + course);
    }
}

class FinalStudentDetails extends Student {
    FinalStudentDetails(String name, int studentId, String institution, String course) {
        super(name, studentId, institution, course);
    }
}

public class StudentDetails {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Enter Student Name: ");
        String name = scan.nextLine();

        System.out.print("Enter Student ID: ");
        int studentId = scan.nextInt();
        scan.nextLine(); 

        System.out.print("Enter Institution Name: ");
        String institution = scan.nextLine();

        System.out.print("Enter Course Name: ");
        String course = scan.nextLine();

        FinalStudentDetails student = new FinalStudentDetails(name, studentId, institution, course);
        student.std_details();
    }
}