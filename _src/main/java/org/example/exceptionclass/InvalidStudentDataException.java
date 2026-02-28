package org.example.exceptionclass;


// create custom exception class for invalid student data
public class InvalidStudentDataException extends RuntimeException {
    public InvalidStudentDataException(String message) {
        super(message);
        System.out.println("Invalid student data: " + message);
    }
}