package com.tap.model; // Package declaration

// Importing required Java and Hibernate classes
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;
import org.hibernate.query.Query;

public class Launch {

    public static void main(String[] args) {
        // Create a Configuration object to configure Hibernate
        Configuration cfg = new Configuration();

        // Load configuration from hibernate.cfg.xml
        cfg.configure();

        // Register the annotated class (Employee entity)
        cfg.addAnnotatedClass(Employee.class);

        // Build the SessionFactory from configuration
        SessionFactory factory = cfg.buildSessionFactory();

        // Open a session to interact with the database
        Session session = factory.openSession();

        // Begin a transaction for database operations
        Transaction transaction = session.beginTransaction();

        // Create Scanner to read user input from console
        Scanner scanner = new Scanner(System.in);

        // Display a simple menu of CRUD operations
        System.out.println("Welcome to Employee CRUD Operations:");
        System.out.println("1. Insert Employee");
        System.out.println("2. Get Employee by ID");
        System.out.println("3. Get All Employees");
        System.out.println("4. Update Email by ID");
        System.out.println("5. Update Salary where salary >= 100000");
        System.out.println("6. Delete Employee by ID");
        System.out.println("7. Delete All Employees");

        // Ask the user to choose an operation
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt(); // Read the user's input

        // Perform different actions based on user choice
        switch (choice) {

            case 1:
                // Case 1: Insert new employee record

                // Get employee details from user
                System.out.print("Enter ID: ");
                int id = scanner.nextInt();

                System.out.print("Enter Name: ");
                String name = scanner.next();

                System.out.print("Enter Email: ");
                String email = scanner.next();

                System.out.print("Enter Role: ");
                String role = scanner.next();

                System.out.print("Enter Salary: ");
                double salary = scanner.nextDouble();

                // Create new Employee object with user data
                Employee emp = new Employee(id, name, email, role, salary);

                // Save the employee object to the database
                session.persist(emp);

                // Commit the transaction to persist changes
                transaction.commit();

                // Display confirmation message
                System.out.println("Successfully inserted: " + emp);
                break;

            case 2:
                // Case 2: Get employee by ID

                // Ask user for the employee ID
                System.out.print("Enter Employee ID: ");
                int getId = scanner.nextInt();

                // Retrieve employee from database
                Employee empOne = session.get(Employee.class, getId);

                // Display the result
                System.out.println(empOne != null ? empOne : "Employee not found.");

                // Commit the transaction
                transaction.commit();
                break;

            case 3:
                // Case 3: Get all employees

                // Create HQL query to fetch all employee records
                Query<Employee> allQuery = session.createQuery("FROM Employee", Employee.class);

                // Execute query and store the result list
                List<Employee> list = allQuery.list();

                // Print each employee
                for (Employee e : list) {
                    System.out.println(e);
                }

                // Commit transaction
                transaction.commit();

                // Confirm listing
                System.out.println("All employees listed.");
                break;

            case 4:
                // Case 4: Update email by ID

                // Get employee ID and new email from user
                System.out.print("Enter employee ID to update: ");
                int updateId = scanner.nextInt();

                System.out.print("Enter new email: ");
                String newEmail = scanner.next();

                // HQL update query to set new email
                String hqlEmail = "UPDATE Employee SET email = :email WHERE id = :id";

                // Create mutation query object
                MutationQuery emailQuery = session.createMutationQuery(hqlEmail);

                // Set parameters to avoid SQL injection
                emailQuery.setParameter("email", newEmail);
                emailQuery.setParameter("id", updateId);

                // Execute update query
                int updatedRows = emailQuery.executeUpdate();

                // Commit changes
                transaction.commit();

                // Display result
                System.out.println(updatedRows > 0 ? "Email updated successfully." : "No record found with ID.");
                break;

            case 5:
                // Case 5: Update salary for employees earning >= 100000

                // Define HQL query to increase salary
                String hqlSalary = "UPDATE Employee SET salary = salary + 1000 WHERE salary >= 1000";

                // Create mutation query
                MutationQuery salaryQuery = session.createMutationQuery(hqlSalary);

                // Execute update
                int count = salaryQuery.executeUpdate();

                // Commit changes
                transaction.commit();

                // Print update count
                System.out.println("Updated salary for " + count + " employee(s).");
                break;

            case 6:
                // Case 6: Delete employee by ID

                // Ask user for ID to delete
                System.out.print("Enter Employee ID to delete: ");
                int deleteId = scanner.nextInt();

                // Fetch employee from DB
                Employee employeeToDelete = session.get(Employee.class, deleteId);

                // Check if employee exists
                if (employeeToDelete != null) {
                    // Remove employee object from DB
                    session.remove(employeeToDelete);

                    // Commit the transaction
                    transaction.commit();

                    // Confirm deletion
                    System.out.println("Employee with ID " + deleteId + " deleted successfully.");
                } else {
                    // Show not found message
                    System.out.println("Employee not found.");

                    // Rollback if no changes made
                    transaction.rollback();
                }
                break;

            case 7:
                // Case 7: Delete all employees

                // Create HQL query to delete all records
                String deleteAllHQL = "DELETE FROM Employee";

                // Create mutation query
                MutationQuery deleteAllQuery = session.createMutationQuery(deleteAllHQL);

                // Execute deletion
                int deletedCount = deleteAllQuery.executeUpdate();

                // Commit changes
                transaction.commit();

                // Confirm how many records deleted
                System.out.println("Deleted " + deletedCount + " employee(s) from the database.");
                break;

            default:
                // Invalid choice handler
                System.out.println("Invalid choice.");

        }

    }
}
