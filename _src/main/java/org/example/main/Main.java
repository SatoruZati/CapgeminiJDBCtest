package org.example.main;

import org.example.dao.MySQLStudent;
import org.example.dao.MyOracleStudent;
import org.example.model.Model;

import java.util.Scanner;

public class Main {

    public void InsertData() {
        // input data into
        String[] studentData01 = {"101", "Lionel Messi", "messi@gmail.com", "20", "1234567890"};
        MySQLStudent student = new MySQLStudent(Integer.parseInt(studentData01[0]), studentData01[1], studentData01[2], Integer.parseInt(studentData01[3]), studentData01[4]);

        String[] studentData02 = {"102", "Cristiano Ronaldo", "ronaldo@gmail.com", "21", "9870654321"};
        MySQLStudent student2 = new MySQLStudent(Integer.parseInt(studentData02[0]), studentData02[1], studentData02[2], Integer.parseInt(studentData02[3]), studentData02[4]);

        String[] studentData03 = {"103", "Kevin De Bruyne", "debruyne@gmail.com", "22", "4567891230"};
        MySQLStudent student3 = new MySQLStudent(Integer.parseInt(studentData03[0]), studentData03[1], studentData03[2], Integer.parseInt(studentData03[3]), studentData03[4]);

        String[] studentData04 = {"104", "Kylian Mbappe", "mbappe@gmail.com", "23", "3216549870"};
        MySQLStudent student4 = new MySQLStudent(Integer.parseInt(studentData04[0]), studentData04[1], studentData04[2], Integer.parseInt(studentData04[3]), studentData04[4]);

        String[] studentData05 = {"105", "Neymar Jr", "neymar@gmail.com", "24", "6543217890"};
        MySQLStudent student5 = new MySQLStudent(Integer.parseInt(studentData05[0]), studentData05[1], studentData05[2], Integer.parseInt(studentData05[3]), studentData05[4]);

        String[] studentData06 = {"106", "Erling Haaland", "haaland@gmail.com", "25", "7891234560"};
        MySQLStudent student6 = new MySQLStudent(Integer.parseInt(studentData06[0]), studentData06[1], studentData06[2], Integer.parseInt(studentData06[3]), studentData06[4]);

        String[] studentData07 = {"107", "Luka Modric", "modric@gmail.com", "26", "4561237890"};
        MySQLStudent student7 = new MySQLStudent(Integer.parseInt(studentData07[0]), studentData07[1], studentData07[2], Integer.parseInt(studentData07[3]), studentData07[4]);

    }

    public static void main(String[] args) {

        Model.CreateTable createTable = new Model.CreateTable();
        createTable.createStudentsTable();

        // menu
        Scanner scanner = new Scanner(System.in);
        System.out.println("Welcome to the Student Management System");
        System.out.println("1. Insert student data");
        System.out.println("2. Retrieve student data");
        System.out.println("3. Update student data");
        System.out.println("4. Delete student data");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if  (choice == 1) {
            Main main = new Main();
            main.InsertData();
        }

        if (choice == 2) {
            Model model = new Model();
            model.RetrieveData();
        }

        if (choice == 3) {
            Model model = new Model();
            Scanner scanner1 = new Scanner(System.in);
            System.out.print("What you want to update? (id, name, email, age, mobile): ");
            String column = scanner1.nextLine();
            System.out.print("Enter the new value: ");
            String newValue = scanner1.nextLine();
            System.out.print("Enter the student id: ");
            int id = scanner1.nextInt();
            if (column.equals("id")) {
                model.UpdateData(column, newValue, id);
            }
            else if (column.equals("name")) {
                model.UpdateData(column, newValue, id);
            }
            else if (column.equals("email")) {
                model.updateStudentEmail(id, newValue);
            }
            else if (column.equals("age")) {
                model.UpdateData(column, newValue, id);
            }
            else if (column.equals("mobile")) {
                model.UpdateData(column, newValue, id);
            }
            else {
                System.out.println("Invalid column name");
            }
        }



    }
}