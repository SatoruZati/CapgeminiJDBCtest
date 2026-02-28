package org.example.model;

import java.sql.SQLException;

public class Model {


    public static void main(String[] args) {
        // postgres
        final String URL = "jdbc:postgresql://localhost:5432/testDB";
        final String USER = "postgres";
        final String PASSWORD = "Xerneas_123";

        try (java.sql.Connection connection = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            System.out.println("Connection successful");
        } catch (java.sql.SQLException e) {
            System.out.println("Connection failed: " + e.getMessage());
        }

        // after connection is successful, create a student object and save it to the database

        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.print("Enter student id: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        System.out.print("Enter student email: ");
        String email = scanner.nextLine();
        System.out.print("Enter student age: ");
        int age = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter student mobile: ");
        String mobile = scanner.nextLine();

        try {
            org.example.dao.Student student = new org.example.dao.Student(id, name, email, age, mobile);
        } catch (org.example.exceptionclass.InvalidStudentDataException e) {
            System.out.println("Failed to create student: " + e.getMessage());
        }

        // after student is created, retrieve all students from the database and print their details
        try (java.sql.Connection connection = java.sql.DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "SELECT * FROM students";
            java.sql.Statement statement = connection.createStatement();
            java.sql.ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                int studentId = resultSet.getInt("id");
                String studentName = resultSet.getString("name");
                String studentEmail = resultSet.getString("email");
                int studentAge = resultSet.getInt("age");
                String studentMobile = resultSet.getString("mobile");

                System.out.println("ID: " + studentId);
                System.out.println("Name: " + studentName);
                System.out.println("Email: " + studentEmail);
                System.out.println("Age: " + studentAge);
                System.out.println("Mobile: " + studentMobile);
                System.out.println("-----------------------");
            }
        } catch (java.sql.SQLException e) {
            System.out.println("Failed to retrieve students: " + e.getMessage());
        }


    }

    public void RetrieveData() {
        // postgres
        final String URL = "jdbc:postgresql://localhost:5432/testDB";
        final String USER = "postgres";
        final String PASSWORD = "Xerneas_123";
        String sql = "SELECT * FROM students";
        try (java.sql.Connection connection = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.Statement statement = connection.createStatement();
             java.sql.ResultSet resultSet = statement.executeQuery(sql)) {

            while (resultSet.next()) {
                int studentId = resultSet.getInt("id");
                String studentName = resultSet.getString("name");
                String studentEmail = resultSet.getString("email");
                int studentAge = resultSet.getInt("age");
                String studentMobile = resultSet.getString("mobile");

                System.out.println("ID: " + studentId);
                System.out.println("Name: " + studentName);
                System.out.println("Email: " + studentEmail);
                System.out.println("Age: " + studentAge);
                System.out.println("Mobile: " + studentMobile);
                System.out.println("-----------------------");
            }
        } catch (java.sql.SQLException e) {
            System.out.println("Failed to retrieve students: " + e.getMessage());
        }
    }

    public static class CreateTable {
        public void createStudentsTable() {
            // postgres
            final String URL = "jdbc:postgresql://localhost:5432/testDB";
            final String USER = "postgres";
            final String PASSWORD = "Xerneas_123";

            // create table students
            String sql = "CREATE TABLE IF NOT EXISTS students (" +
                    "id INT PRIMARY KEY," +
                    "name VARCHAR(50) NOT NULL," +
                    "email VARCHAR(50) NOT NULL," +
                    "age INT NOT NULL," +
                    "mobile VARCHAR(20) NOT NULL" +
                    ")";

            try {
                java.sql.Connection connection = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
                java.sql.Statement statement = connection.createStatement();
                statement.execute(sql);
                System.out.println("Table created successfully");
            } catch (java.sql.SQLException e) {
                System.out.println("Failed to create table: " + e.getMessage());
            }
        }
    }

    public static void updateStudentEmail(int id, String newEmail) {
        // postgres
        final String URL = "jdbc:postgresql://localhost:5432/testDB";
        final String USER = "postgres";
        final String PASSWORD = "Xerneas_123";

        String sql = "UPDATE students SET email = ? WHERE id = ?";
        // update email of student with given id
        try (java.sql.Connection connection = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, newEmail);
            statement.setInt(2, id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public static void updateStudentMobile(int id, String newMobile) {
        // postgres
        final String URL = "jdbc:postgresql://localhost:5432/testDB";
        final String USER = "postgres";
        final String PASSWORD = "Xerneas_123";

        String sql = "UPDATE students SET mobile = ? WHERE id = ?";

        try (java.sql.Connection connection = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setString(1, newMobile);
            statement.setInt(2, id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateStudentAge(int id, int newAge) {
        // postgres
        final String URL = "jdbc:postgresql://localhost:5432/testDB";
        final String USER = "postgres";
        final String PASSWORD = "Xerneas_123";

        String sql = "UPDATE students SET age = ? WHERE id = ?";

        try {
            java.sql.Connection connection = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
            java.sql.PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, newAge);
            statement.setInt(2, id);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void updateId(int oldId, int newId, String mobile) {
        // postgres
        final String URL = "jdbc:postgresql://localhost:5432/testDB";
        final String USER = "postgres";
        final String PASSWORD = "Xerneas_123";

        String sql = "UPDATE students SET id = ? WHERE id = ? AND mobile = ?";

        try {
            java.sql.Connection connection = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
            java.sql.PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, newId);
            statement.setInt(2, oldId);
            statement.setString(3, mobile);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    // delete student with given id and mobile number
    public void deleteStudent(int id, String mobile) {
        // postgres
        final String URL = "jdbc:postgresql://localhost:5432/testDB";
        final String USER = "postgres";
        final String PASSWORD = "Xerneas_123";

        String sql = "DELETE FROM students WHERE id = ? AND mobile = ?";

        String confirmationMessage = "Are you sure you want to delete student with id " + id + " and mobile " + mobile + "? (y/n)";
        java.util.Scanner scanner = new java.util.Scanner(System.in);
        System.out.println(confirmationMessage);
        String userInput = scanner.nextLine();

        if  (confirmationMessage.equalsIgnoreCase("y")) {
            try {
                java.sql.Connection connection = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
                java.sql.PreparedStatement statement = connection.prepareStatement(sql);
                statement.setInt(1, id);
                statement.setString(2, mobile);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }
        else {
            System.out.println("Deletion cancelled.");
        }
    }

}
