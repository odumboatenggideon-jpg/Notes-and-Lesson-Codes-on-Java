package StudentInfo;

import java.util.Scanner;

public class StudentInfo {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Variables
        String name;
        String indexNumber;
        String gender;
        String department;
        String adultStatus;
        String academicClass;

        int age;
        int level;
        double gpa;

        // Input Student Information
        System.out.print("Enter Student Full Name: ");
        name = input.nextLine();

        System.out.print("Enter Student Index Number: ");
        indexNumber = input.nextLine();

        System.out.print("Enter Student Age: ");
        age = input.nextInt();
        input.nextLine(); // Clears the Enter key from the buffer

        System.out.print("Enter Student Gender: ");
        gender = input.nextLine();

        System.out.print("Enter Student Department: ");
        department = input.nextLine();

        System.out.print("Enter Student Level: ");
        level = input.nextInt();

        System.out.print("Enter Student GPA: ");
        gpa = input.nextDouble();

        // Determine Adult Status
        if (age >= 18) {
            adultStatus = "YES";
        } else {
            adultStatus = "NO";
        }

        // Determine Academic Classification
        if (gpa < 0 || gpa > 4.0) {
            academicClass = "Invalid GPA";
        } else if (gpa >= 3.5) {
            academicClass = "First Class";
        } else if (gpa >= 3.0) {
            academicClass = "Second Class Upper";
        } else if (gpa >= 2.5) {
            academicClass = "Second Class Lower";
        } else {
            academicClass = "Pass";
        }

        // Display Student Profile
        System.out.println("\n========== STUDENT PROFILE ==========");
        System.out.println("Name: " + name);
        System.out.println("Index Number: " + indexNumber);
        System.out.println("Age: " + age + " years");
        System.out.println("Gender: " + gender);
        System.out.println("Department: " + department);
        System.out.println("Level: " + level);
        System.out.println("GPA: " + gpa);
        System.out.println("Adult Status: " + adultStatus);
        System.out.println("Academic Class: " + academicClass);
        System.out.println("=====================================");

        input.close();
    }
}