## Assessment Question

**Title:** Student Management System using JDBC with Runtime Polymorphism and Custom Exception

Design and implement a **console-based Student Management System** using **Java and JDBC**.

---

### Your application must demonstrate:

* Runtime Polymorphism
* Code Reusability and Readability
* Input Validation
* Custom Exception Handling

---

### Functional Requirements

The system should provide the following operations:

* Add a new student
* View all students
* Update student details
* Delete a student

All database operations must be performed using **JDBC**.

---

### Technical Requirements

* Create a **Student** class with appropriate fields:

    * id
    * name
    * email
    * age
    * mobile

* Create a **StudentDAO** interface declaring all **CRUD** methods.

* Create at least **two implementation classes** of StudentDAO
  (example: MySQLStudentDAO, OracleStudentDAO).

* Demonstrate **runtime polymorphism** by using an interface reference to access implementation class objects.

* Use **PreparedStatement** for all database operations.

---

### Validation Requirement (Mandatory)

While inserting a student:

* Name must not be empty or numeric.
* Email must contain `@`.
* Age must be a positive number.
* Mobile number must contain exactly **10 digits**.

If validation fails, you must throw a **custom checked exception** named:

**InvalidStudentDataException**

Handle this exception properly in the main class and display a meaningful message.

---

### Project Structure Requirement

Organize your project into proper packages to improve readability and reusability:

* model
* dao
* exception
* main

---

### Expected Outcome

* The program should display a **menu-driven console interface** and perform operations based on user choice.
* The implementation must clearly show:

    * Runtime polymorphism
    * Custom exception usage

---
