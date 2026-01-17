package app;

import dao.StudentDAO;
import model.Student;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n===== Student Management System (MySQL) =====");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Search by ID");
            System.out.println("4. Display All");
            System.out.println("5. Sort by Marks");
            System.out.println("6. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Age: ");
                    int age = sc.nextInt();

                    System.out.print("Marks: ");
                    double marks = sc.nextDouble();

                    dao.addStudent(new Student(id, name, age, marks));
                }

                case 2 -> {
                    System.out.print("Enter ID: ");
                    dao.deleteStudent(sc.nextInt());
                }

                case 3 -> {
                    System.out.print("Enter ID: ");
                    Student s = dao.searchById(sc.nextInt());
                    System.out.println(s != null ? s : "Not found!");
                }

                case 4 -> {
                    List<Student> list = dao.getAllStudents();
                    for (Student s : list) {
                        System.out.println(s);
                    }
                }

                case 5 -> {
                    List<Student> list = dao.sortByMarks();
                    for (Student s : list) {
                        System.out.println(s);
                    }
                }

                case 6 -> System.exit(0);

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
