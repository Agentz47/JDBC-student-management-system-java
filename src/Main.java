import dao.StudentDAO;
import model.Student;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentDAO dao =
                new StudentDAO();

        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {

            System.out.println("\n==== STUDENT MENU ====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student");
            System.out.println("5. Delete Student");
            System.out.println("6. Sort Student By Name");
            System.out.println("7. Exit");

            System.out.println("Enter Choice: ");

            int choice;

            try {

                choice = scanner.nextInt();
                scanner.nextLine();

            } catch (InputMismatchException e) {

                System.out.println("Please enter a number!");

                scanner.nextLine();

                continue;
            }

            switch (choice) {

                case 1:
                    System.out.println("Enter Student ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    if (id <= 0) {
                        System.out.println("Id must be greater than 0!");

                        break;
                    }

                    if (dao.idExists(id)) {

                        System.out.println("Student ID already exists!");

                        break;

                    }

                    System.out.println("Enter Student Name: ");
                    String name = scanner.nextLine();

                    if (name.isBlank()) {

                        System.out.println("Name cannot be empty!");

                        break;
                    }

                    System.out.println("Enter Student Age: ");
                    int age = scanner.nextInt();
                    scanner.nextLine();

                    if (age <= 16) {

                        System.out.println("Age Must be Over 16!");

                        break;

                    }

                    System.out.println("Enter Course Name: ");
                    String course = scanner.nextLine();

                    if (course.isBlank()) {

                        System.out.println("Course cannot be empty!");

                        break;

                    }

                    Student newStudent = new Student(id, name, age, course);

                    dao.addStudent(newStudent);

                    break;

                case 2:
                    dao.viewAllStudents();

                    break;

                case 3:
                    System.out.println("Enter Student ID: ");

                    int searchId = scanner.nextInt();
                    scanner.nextLine();

                    dao.searchStudent(searchId);

                    break;

                case 4:
                    System.out.println("Enter Student ID to Update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Enter New Name: ");
                    String newName = scanner.nextLine();
                    if (newName.isBlank()) {

                        System.out.println("Name cannot be empty!");

                        break;
                    }

                    System.out.println("Enter New Age: ");
                    int newAge = scanner.nextInt();
                    scanner.nextLine();
                    if (newAge <= 16) {
                        System.out.println("AGE must be greater than 16!");

                        break;
                    }


                    System.out.println("Enter New Course: ");
                    String newCourse = scanner.nextLine();
                    if (newCourse.isBlank()) {

                        System.out.println("Course cannot be empty");

                        break;
                    }

                    dao.updateStudent(
                            updateId,
                            newName,
                            newAge,
                            newCourse
                    );

                    break;

                case 5:
                    System.out.println("Enter Student ID to Delete: ");
                    int deleteId = scanner.nextInt();
                    scanner.nextLine();

                    dao.deleteStudent(deleteId);

                    break;

                case 6:
                    dao.sortStudentsByName();

                    break;

                case 7:
                    System.out.println("Goodbye!");

                    running = false;

                    break;

                default:

                    System.out.println("Invalid Choice!");

                    break;
            }
        }
    }
}
