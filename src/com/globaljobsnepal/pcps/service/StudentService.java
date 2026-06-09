package com.globaljobsnepal.pcps.service;

import com.globaljobsnepal.pcps.db.DbConnection;
import com.globaljobsnepal.pcps.model.Student;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 * -------------------------------------------------------------
 * |   Author      : Himal Rai
 * |   Department  : JAVA
 * |   Company     : DIGI Hub
 * |   Created     : 6/8/2026 7:29 AM
 * -------------------------------------------------------------
 * StudentService handles all database operations for the Student entity.
 * It acts as the Data Access Object (DAO) layer, performing CRUD
 * operations using JDBC PreparedStatement for SQL injection prevention.
 */
public class StudentService {

    /**
     * Inserts a new student record into the 'students' table.
     * Uses PreparedStatement with parameterized query.
     *
     * @param student the Student object containing data to insert
     * @throws Exception if database connection or query fails
     */
    public void insertStudent(Student student) throws Exception {
        // Get database connection from utility class
        Connection conn = DbConnection.getConnection();
        // SQL query with parameter placeholders to prevent SQL injection
        String sql = "INSERT INTO students (full_name, email, address, phone_number) VALUES (?, ?, ?, ?)";

        // Create PreparedStatement with the SQL query
        PreparedStatement preparedStatement = conn.prepareStatement(sql);
        // Set each parameter using the Student object's getters
        preparedStatement.setString(1, student.getFullName());
        preparedStatement.setString(2, student.getEmail());
        preparedStatement.setString(3, student.getAddress());
        preparedStatement.setString(4, student.getPhoneNumber());

        // Execute the insert and get number of affected rows
        int i = preparedStatement.executeUpdate();
        System.out.println("Inserted " + i + " row(s) into database");

        // Close resources to prevent memory leaks
        preparedStatement.close();
        conn.close();
    }

    /**
     * Retrieves all student records from the database.
     * Orders results by ID for consistent display.
     *
     * @return List of all Student objects
     * @throws Exception if database connection or query fails
     */
    public List<Student> getAllStudents() throws Exception {
        Connection conn = DbConnection.getConnection();
        // Select all students ordered by their ID
        String sql = "SELECT * FROM students ORDER BY id";
        PreparedStatement preparedStatement = conn.prepareStatement(sql);

        // Execute the query and get the result set
        ResultSet resultSet = preparedStatement.executeQuery();
        // List to hold all Student objects
        List<Student> list = new ArrayList<>();

        // Iterate through each row in the result set
        while (resultSet.next()) {
            // Create a new Student object and populate from the result set
            Student student = new Student();
            student.setId(resultSet.getInt("id"));
            student.setFullName(resultSet.getString("full_name"));
            student.setEmail(resultSet.getString("email"));
            student.setAddress(resultSet.getString("address"));
            student.setPhoneNumber(resultSet.getString("phone_number"));
            // Add the student to the list
            list.add(student);
        }

        // Close all resources
        resultSet.close();
        preparedStatement.close();
        conn.close();
        // Return the list of all students
        return list;
    }

    /**
     * Fetches a single student record by its primary key ID.
     * Uses PreparedStatement with a WHERE clause placeholder.
     *
     * @param id the ID of the student to fetch
     * @return Student object if found, or null if not found
     * @throws Exception if database connection or query fails
     */
    public Student getStudentById(int id) throws Exception {
        Connection conn = DbConnection.getConnection();
        // Parameterized query to find student by ID
        String sql = "SELECT * FROM students WHERE id = ?";
        PreparedStatement preparedStatement = conn.prepareStatement(sql);
        // Set the ID parameter
        preparedStatement.setInt(1, id);

        // Execute the query
        ResultSet resultSet = preparedStatement.executeQuery();

        // If a matching row is found, populate and return the Student object
        while (resultSet.next()) {
            Student student = new Student();
            student.setId(resultSet.getInt("id"));
            student.setFullName(resultSet.getString("full_name"));
            student.setEmail(resultSet.getString("email"));
            student.setAddress(resultSet.getString("address"));
            student.setPhoneNumber(resultSet.getString("phone_number"));
            return student;
        }

        // Close resources before returning null
        resultSet.close();
        preparedStatement.close();
        conn.close();
        // Return null if no student found with the given ID
        return null;
    }

    /**
     * Deletes a student record by its ID.
     * Uses PreparedStatement with parameterized DELETE query.
     *
     * @param id the ID of the student to delete
     * @throws Exception if database connection or query fails
     */
    public void deleteStudent(int id) throws Exception {
        Connection connection = DbConnection.getConnection();
        // Parameterized DELETE query
        String sql = "DELETE FROM students WHERE id = ?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        // Set the ID parameter
        preparedStatement.setInt(1, id);

        // Execute the delete and get number of affected rows
        int i = preparedStatement.executeUpdate();
        System.out.println("Deleted " + i + " row(s) from database");

        // Close resources
        preparedStatement.close();
        connection.close();
    }

    /**
     * Updates an existing student record with new data.
     * All fields (name, email, address, phone) are updated for the given ID.
     *
     * @param student the Student object containing updated data
     * @throws Exception if database connection or query fails
     */
    public void updateStudent(Student student) throws Exception {
        // SQL query to update all fields identified by ID
        String sql = "UPDATE students SET full_name = ?, email = ?, address = ?, phone_number = ? WHERE id = ?";

        Connection connection = DbConnection.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        // Set all field parameters from the Student object
        preparedStatement.setString(1, student.getFullName());
        preparedStatement.setString(2, student.getEmail());
        preparedStatement.setString(3, student.getAddress());
        preparedStatement.setString(4, student.getPhoneNumber());
        // Set the ID in the WHERE clause
        preparedStatement.setInt(5, student.getId());

        // Execute the update and get number of affected rows
        int i = preparedStatement.executeUpdate();
        System.out.println("Updated " + i + " row(s) into database");

        // Close resources
        preparedStatement.close();
        connection.close();
    }
}
