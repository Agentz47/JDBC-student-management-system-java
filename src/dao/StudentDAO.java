package dao;

import database.DBConnection;
import model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Collections;

public class StudentDAO {

    public boolean idExists(int id) {
        String sql =
                "SELECT * FROM students WHERE id = ?";

        try {
            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, id);

            try (ResultSet resultSet =
                    statement.executeQuery()) {

                return resultSet.next();

            }

        }catch (Exception e) {

            e.printStackTrace();

        }
        return false;

    }

    public void addStudent(Student student) {

        String sql =
                "INSERT INTO students(id, name, age, course) VALUES (?, ?, ?, ?)";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(
                    1,
                    student.getId()
            );

            statement.setString(
                    2,
                    student.getName()
            );

            statement.setInt(
                    3,
                    student.getAge()
            );

            statement.setString(
                    4,
                    student.getCourse()
            );

            int rowsCreated =
            statement.executeUpdate();

            if (rowsCreated > 0) {

                System.out.println("Student Added Successfully!");

            } else {

                System.out.println("Failed to Add a Student!");
            }

            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void viewAllStudents() {

        String sql =
                "SELECT * FROM students";

        try {

            Connection connection =
                    DBConnection.getConnection();

            Statement statement =
                    connection.createStatement();

            ResultSet resultSet =
                    statement.executeQuery(sql);

            boolean found = false;

            while (resultSet.next()) {

                found = true;

                int id =
                        resultSet.getInt("id");

                String name =
                        resultSet.getNString("name");

                int age =
                        resultSet.getInt("age");

                String course =
                        resultSet.getString("course");

                System.out.println(
                        id + " | " +
                                name + " | " +
                                age + " | " +
                                course
                );
            }

            if (!found) {

                System.out.println("No students Found!");
            }

            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

    }

    public void searchStudent(int id) {

        String sql =
                "SELECT * FROM students WHERE id = ?";

        try {
            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, id);

            ResultSet resultSet =
                    statement.executeQuery();

            if (resultSet.next()) {


                String name =
                        resultSet.getString("name");

                int age =
                        resultSet.getInt("age");

                String course =
                        resultSet.getString("course");

                int studentID =
                        resultSet.getInt("id");

                System.out.println(
                        id + " | " +
                                name + " | " +
                                age + " | " +
                                course
                );

            } else {

                System.out.println("Student Not Found!");
            }

            connection.close();

        } catch (Exception e) {

            e.printStackTrace();

        }
    }

    public void updateStudent(
            int id,
            String newName,
            int newAge,
            String newCourse
    ) {

        String sql =
                "UPDATE students SET name = ?, age = ?, course = ? WHERE id = ?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setString(
                    1, newName);

            statement.setInt(
                    2, newAge);

            statement.setString(
                    3, newCourse);

            statement.setInt(
                    4, id);

            int rowsUpdated =
            statement.executeUpdate();

            if (rowsUpdated > 0) {

                System.out.println("Student Updated Successfully!");

            } else {

                System.out.println("Student Not Found!");
            }

            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void deleteStudent(
            int id
    ) {
        String sql =
                "DELETE FROM students WHERE id = ?";

        try {

            Connection connection =
                    DBConnection.getConnection();

            PreparedStatement statement =
                    connection.prepareStatement(sql);

            statement.setInt(1, id);

            int rowsDeleted =
            statement.executeUpdate();

            if (rowsDeleted > 0) {

                System.out.println("Student Deleted Successfully!");

            } else {

                System.out.println("Student Not Found!");

            }

            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    public void sortStudentsByName() {

        System.out.println("This feature will be coming soon!");
    }
}
