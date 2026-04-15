import java.util.ArrayList;
import java.util.Scanner;

class Student {
    int id;
    String name;
    String department;

    Student(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }
}

public class departmentstudentrecordmanagementsystem{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n1. Add Student  2. Display  3. Search  4. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Department: ");
                String dept = sc.nextLine();

                students.add(new Student(id, name, dept));
                System.out.println("Student Added Successfully!");

            } 
            else if (choice == 2) {
                if (students.isEmpty()) {
                    System.out.println("No records found!");
                } else {
                    for (Student s : students) {
                        System.out.println(s.id + " " + s.name + " " + s.department);
                    }
                }

            } 
            else if (choice == 3) {
                System.out.print("Enter ID to search: ");
                int searchId = sc.nextInt();

                boolean found = false;
                for (Student s : students) {
                    if (s.id == searchId) {
                        System.out.println("Found: " + s.id + " " + s.name + " " + s.department);
                        found = true;
                        break;
                    }
                }

                if (!found) {
                    System.out.println("Student Not Found!");
                }

            } 
            else if (choice == 4) {
                System.out.println("Exiting system...");
                break;

            } 
            else {
                System.out.println("Invalid Choice!");
            }
        }

        sc.close();
    }
}