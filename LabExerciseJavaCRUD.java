/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author joax
 */
import java.sql.*;
import java.util.Scanner;

public class LabExerciseJavaCRUD {
    // Database connection details
    private static final String URL = "jdbc:mysql://localhost:3306/payrolldb";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    private static Connection connection;
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        try {
            // Load MySQL JDBC Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Connect to database
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
            
            boolean exit = false;
            while (!exit) {
                displayMenu();
                System.out.print("Choose option: ");
                
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                switch (choice) {
                    case 1:
                        addEmployee();
                        break;
                    case 2:
                        viewEmployees();
                        break;
                    case 3:
                        editEmployee();
                        break;
                    case 4:
                        deleteEmployee();
                        break;
                    case 5:
                        exit = true;
                        break;
                    default:
                        System.out.println("Invalid option!");
                }
            }
            
            connection.close();
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    private static void displayMenu() {
        System.out.println("\n--- PAYROLL SYSTEM (JDBC) ---");
        System.out.println("1. Add Employee");
        System.out.println("2. View Employees");
        System.out.println("3. Edit Employee");
        System.out.println("4. Delete Employee");
        System.out.println("5. Exit");
    }
    
    // Method to add employee
    private static void addEmployee() {
        try {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            
            System.out.print("Enter Rate per Hour: ");
            double rate = scanner.nextDouble();
            
            System.out.print("Enter Hours Worked: ");
            double hours = scanner.nextDouble();
            
            // Calculate salary
            double salary = rate * hours;
            
            // SQL query
            String sql = "INSERT INTO employees (name, rate_per_hour, hours_worked, salary) VALUES (?, ?, ?, ?)";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, name);
            statement.setDouble(2, rate);
            statement.setDouble(3, hours);
            statement.setDouble(4, salary);
            
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee added successfully!\n");
            }
            
            statement.close();
            
        } catch (Exception e) {
            System.out.println("Error adding employee: " + e.getMessage());
        }
    }
    
    // Method to view all employees
    private static void viewEmployees() {
        try {
            String sql = "SELECT * FROM employees";
            Statement statement = connection.createStatement();
            ResultSet result = statement.executeQuery(sql);
            
            System.out.println("\nID | Name | Rate/hr | Hours | Salary");
            
            // Print data
            boolean hasRecords = false;
            while (result.next()) {
                hasRecords = true;
                int id = result.getInt("id");
                String name = result.getString("name");
                double rate = result.getDouble("rate_per_hour");
                double hours = result.getDouble("hours_worked");
                double salary = result.getDouble("salary");
                
                System.out.println(id + " | " + name + " | " + rate + " | " + hours + " | " + salary);
            }
            
            if (!hasRecords) {
                System.out.println("No records found.");
            }
            
            System.out.println();
            
            result.close();
            statement.close();
            
        } catch (Exception e) {
            System.out.println("Error viewing employees: " + e.getMessage());
        }
    }
    
    // Method to edit employee
    private static void editEmployee() {
        try {
            System.out.print("Enter Employee ID to Edit: ");
            int id = scanner.nextInt();
            
            System.out.print("Enter new Rate per Hour: ");
            double newRate = scanner.nextDouble();
            
            System.out.print("Enter new Hours Worked: ");
            double newHours = scanner.nextDouble();
            
            // Calculate new salary
            double newSalary = newRate * newHours;
            
            // SQL query
            String sql = "UPDATE employees SET rate_per_hour = ?, hours_worked = ?, salary = ? WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setDouble(1, newRate);
            statement.setDouble(2, newHours);
            statement.setDouble(3, newSalary);
            statement.setInt(4, id);
            
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee updated successfully!\n");
            } else {
                System.out.println("Employee not found!\n");
            }
            
            statement.close();
            
        } catch (Exception e) {
            System.out.println("Error updating employee: " + e.getMessage());
        }
    }
    
    // Method to delete employee
    private static void deleteEmployee() {
        try {
            System.out.print("Enter Employee ID to Delete: ");
            int id = scanner.nextInt();
            
            // SQL query
            String sql = "DELETE FROM employees WHERE id = ?";
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setInt(1, id);
            
            int rows = statement.executeUpdate();
            if (rows > 0) {
                System.out.println("Employee deleted!\n");
            } else {
                System.out.println("Employee not found!\n");
            }
            
            statement.close();
            
        } catch (Exception e) {
            System.out.println("Error deleting employee: " + e.getMessage());
        }
    }
}