package com.globaljobsnepal.pcps.service;

import com.globaljobsnepal.pcps.db.DbConnection;
import com.globaljobsnepal.pcps.model.Teacher;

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
 * TeacherService handles all database operations for the Teacher entity.
 * It acts as the Data Access Object (DAO) layer, performing CRUD
 * operations using JDBC PreparedStatement for SQL injection prevention.
 */
public class TeacherService {

    /**
     * Inserts a new teacher record into the 'teachers' table.
     * Uses PreparedStatement with parameterized query.
     *
     * @param teacher the Teacher object containing data to insert
     * @throws Exception if database connection or query fails
     */
    public void insertTeacher(Teacher teacher) throws Exception {
        // Get database connection from utility class
        Connection conn = DbConnection.getConnection();
        // SQL query with parameter placeholders to prevent SQL injection
        String sql = "INSERT INTO teachers (full_name, email, address, phone_number) VALUES (?, ?, ?, ?)";

        // Create PreparedStatement with the SQL query
        PreparedStatement preparedStatement = conn.prepareStatement(sql);
        // Set each parameter using the Teacher object's getters
        preparedStatement.setString(1, teacher.getFullName());
        preparedStatement.setString(2, teacher.getEmail());
        preparedStatement.setString(3, teacher.getAddress());
        preparedStatement.setString(4, teacher.getPhoneNumber());

        // Execute the insert and get number of affected rows
        int i = preparedStatement.executeUpdate();
        System.out.println("Inserted " + i + " row(s) into database");

        // Close resources to prevent memory leaks
        preparedStatement.close();
        conn.close();
    }

    /**
     * Retrieves all teacher records from the database.
     * Orders results by ID for consistent display.
     *
     * @return List of all Teacher objects
     * @throws Exception if database connection or query fails
     */
    public List<Teacher> getAllTeachers() throws Exception {
        Connection conn = DbConnection.getConnection();
        // Select all teachers ordered by their ID
        String sql = "SELECT * FROM teachers ORDER BY id";
        PreparedStatement preparedStatement = conn.prepareStatement(sql);

        // Execute the query and get the result set
        ResultSet resultSet = preparedStatement.executeQuery();
        // List to hold all Teacher objects
        List<Teacher> list = new ArrayList<>();

        // Iterate through each row in the result set
        while (resultSet.next()) {
            // Create a new Teacher object and populate from the result set
            Teacher teacher = new Teacher();
            teacher.setId(resultSet.getInt("id"));
            teacher.setFullName(resultSet.getString("full_name"));
            teacher.setEmail(resultSet.getString("email"));
            teacher.setAddress(resultSet.getString("address"));
            teacher.setPhoneNumber(resultSet.getString("phone_number"));
            // Add the teacher to the list
            list.add(teacher);
        }

        // Close all resources
        resultSet.close();
        preparedStatement.close();
        conn.close();
        // Return the list of all teachers
        return list;
    }

    /**
     * Fetches a single teacher record by its primary key ID.
     * Uses PreparedStatement with a WHERE clause placeholder.
     *
     * @param id the ID of the teacher to fetch
     * @return Teacher object if found, or null if not found
     * @throws Exception if database connection or query fails
     */
    public Teacher getTeacherById(int id) throws Exception {
        Connection conn = DbConnection.getConnection();
        // Parameterized query to find teacher by ID
        String sql = "SELECT * FROM teachers WHERE id = ?";
        PreparedStatement preparedStatement = conn.prepareStatement(sql);
        // Set the ID parameter
        preparedStatement.setInt(1, id);

        // Execute the query
        ResultSet resultSet = preparedStatement.executeQuery();

        // If a matching row is found, populate and return the Teacher object
        while (resultSet.next()) {
            Teacher teacher = new Teacher();
            teacher.setId(resultSet.getInt("id"));
            teacher.setFullName(resultSet.getString("full_name"));
            teacher.setEmail(resultSet.getString("email"));
            teacher.setAddress(resultSet.getString("address"));
            teacher.setPhoneNumber(resultSet.getString("phone_number"));
            return teacher;
        }

        // Close resources before returning null
        resultSet.close();
        preparedStatement.close();
        conn.close();
        // Return null if no teacher found with the given ID
        return null;
    }

    /**
     * Deletes a teacher record by its ID.
     * Uses PreparedStatement with parameterized DELETE query.
     *
     * @param id the ID of the teacher to delete
     * @throws Exception if database connection or query fails
     */
    public void deleteTeacher(int id) throws Exception {
        Connection connection = DbConnection.getConnection();
        // Parameterized DELETE query
        String sql = "DELETE FROM teachers WHERE id = ?";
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
     * Updates an existing teacher record with new data.
     * All fields (name, email, address, phone) are updated for the given ID.
     *
     * @param teacher the Teacher object containing updated data
     * @throws Exception if database connection or query fails
     */
    public void updateTeacher(Teacher teacher) throws Exception {
        // SQL query to update all fields identified by ID
        String sql = "UPDATE teachers SET full_name = ?, email = ?, address = ?, phone_number = ? WHERE id = ?";

        Connection connection = DbConnection.getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        // Set all field parameters from the Teacher object
        preparedStatement.setString(1, teacher.getFullName());
        preparedStatement.setString(2, teacher.getEmail());
        preparedStatement.setString(3, teacher.getAddress());
        preparedStatement.setString(4, teacher.getPhoneNumber());
        // Set the ID in the WHERE clause
        preparedStatement.setInt(5, teacher.getId());

        // Execute the update and get number of affected rows
        int i = preparedStatement.executeUpdate();
        System.out.println("Updated " + i + " row(s) into database");

        // Close resources
        preparedStatement.close();
        connection.close();
    }
}
