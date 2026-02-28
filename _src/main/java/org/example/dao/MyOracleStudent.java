package org.example.dao;

import org.example.exceptionclass.InvalidStudentDataException;

public class MyOracleStudent {
    private int id;
    private String name;
    private String email;
    private int age;
    private String mobile;

    final String URL = "jdbc:postgresql://localhost:5432/testDB";
    final String USER = "postgres";
    final String PASSWORD = "Xerneas_123";



    public MyOracleStudent(int id, String name, String email, int age, String mobile) {

        // perform checks:
        if (id <= 0) {
            throw new InvalidStudentDataException("ID must be a positive integer.");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidStudentDataException("Name cannot be null or empty.");
        }
        // if name contains numbers or special characters, throw exception
        if (!name.matches("[a-zA-Z ]+")) {
            throw new InvalidStudentDataException("Name can only contain letters and spaces.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new InvalidStudentDataException("Email cannot be null or empty.");
        }
        // if email does not contain @ or ., throw exception
        if (!email.contains("@") || !email.contains(".")) {
            throw new InvalidStudentDataException("Email must contain @ and .");
        }
        if (age <= 0) {
            throw new InvalidStudentDataException("Age must be a positive integer.");
        }
        if (mobile == null || mobile.trim().isEmpty()) {
            throw new InvalidStudentDataException("Mobile cannot be null or empty.");
        }
        // if mobile does not contain only numbers, throw exception
        if (!mobile.matches("\\d+")) {
            throw new InvalidStudentDataException("Mobile can only contain numbers.");
        }
        if (mobile.length() != 10) {
            throw new InvalidStudentDataException("Mobile must be 10 digits long.");
        }
        else {
            this.id = id;
            this.name = name;
            this.email = email;
            this.age = age;
            this.mobile = mobile;
            save();
            System.out.println("Student with id " + this.id + " has been saved.");
        }

    }

    // push student data to postgres database
    public void save() {

        String sql = "INSERT INTO students (id, name, email, age, mobile) VALUES (?, ?, ?, ?, ?)";

        try (java.sql.Connection connection = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            statement.setString(2, name);
            statement.setString(3, email);
            statement.setInt(4, age);
            statement.setString(5, mobile);

            int result = statement.executeUpdate();
            if (result > 0) {
                System.out.println("Student saved successfully.");
            } else {
                System.out.println("Failed to save student.");
            }
        }
        catch (java.sql.SQLException e) {
            System.out.println("Error saving student: " + e.getMessage());
        }

    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public int getAge() {
        return age;
    }

    public String getMobile() {
        return mobile;
    }

    public void getStudentInfo(){
        // postgres
        String sql = "SELECT * FROM students WHERE id = ?";
        try (java.sql.Connection connection = java.sql.DriverManager.getConnection(URL, USER, PASSWORD);
             java.sql.PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, id);
            java.sql.ResultSet resultSet = statement.executeQuery();

            if (resultSet.next()) {
                System.out.println("ID: " + resultSet.getInt("id"));
                System.out.println("Name: " + resultSet.getString("name"));
                System.out.println("Email: " + resultSet.getString("email"));
                System.out.println("Age: " + resultSet.getInt("age"));
                System.out.println("Mobile: " + resultSet.getString("mobile"));
            } else {
                System.out.println("Student not found.");
            }
        } catch (java.sql.SQLException e) {
            System.out.println("Error retrieving student info: " + e.getMessage());
        }
    }


}
