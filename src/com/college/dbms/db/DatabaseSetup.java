package com.college.dbms.db;

import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Creates required tables if they do not exist.
 */
public final class DatabaseSetup {
    private DatabaseSetup() {
    }

    public static void initializeDatabase() {
    String createDepartment = "CREATE TABLE IF NOT EXISTS department (" +
        "department_id INT PRIMARY KEY, " +
        "department_name VARCHAR(50), " +
        "location VARCHAR(50)" +
        ")";

    String createStudent = "CREATE TABLE IF NOT EXISTS student (" +
        "student_id INT PRIMARY KEY, " +
        "name VARCHAR(50), " +
        "dob DATE, " +
        "gender VARCHAR(10), " +
        "address VARCHAR(100), " +
        "department_id INT, " +
        "FOREIGN KEY (department_id) REFERENCES department(department_id)" +
        ")";

    String createFaculty = "CREATE TABLE IF NOT EXISTS faculty (" +
        "faculty_id INT PRIMARY KEY, " +
        "name VARCHAR(50), " +
        "email VARCHAR(50), " +
        "phone VARCHAR(15), " +
        "department_id INT, " +
        "FOREIGN KEY (department_id) REFERENCES department(department_id)" +
        ")";

    String createCourse = "CREATE TABLE IF NOT EXISTS course (" +
        "course_id INT PRIMARY KEY, " +
        "course_name VARCHAR(50), " +
        "credits INT, " +
        "department_id INT, " +
        "FOREIGN KEY (department_id) REFERENCES department(department_id)" +
        ")";

    String createEnrollment = "CREATE TABLE IF NOT EXISTS enrollment (" +
        "enrollment_id INT PRIMARY KEY, " +
        "student_id INT, " +
        "course_id INT, " +
        "semester VARCHAR(10), " +
        "FOREIGN KEY (student_id) REFERENCES student(student_id), " +
        "FOREIGN KEY (course_id) REFERENCES course(course_id)" +
        ")";

    String createTeaches = "CREATE TABLE IF NOT EXISTS teaches (" +
        "faculty_id INT, " +
        "course_id INT, " +
        "PRIMARY KEY (faculty_id, course_id), " +
        "FOREIGN KEY (faculty_id) REFERENCES faculty(faculty_id), " +
        "FOREIGN KEY (course_id) REFERENCES course(course_id)" +
        ")";

    String createExam = "CREATE TABLE IF NOT EXISTS exam (" +
        "exam_id INT PRIMARY KEY, " +
        "course_id INT, " +
        "exam_date DATE, " +
        "type VARCHAR(20), " +
        "FOREIGN KEY (course_id) REFERENCES course(course_id)" +
        ")";

    String createResult = "CREATE TABLE IF NOT EXISTS result (" +
        "result_id INT PRIMARY KEY, " +
        "student_id INT, " +
        "exam_id INT, " +
        "marks INT, " +
        "grade VARCHAR(5), " +
        "FOREIGN KEY (student_id) REFERENCES student(student_id), " +
        "FOREIGN KEY (exam_id) REFERENCES exam(exam_id)" +
        ")";

    String createAttendance = "CREATE TABLE IF NOT EXISTS attendance (" +
        "student_id INT, " +
        "course_id INT, " +
        "attendance_date DATE, " +
        "status VARCHAR(10), " +
        "PRIMARY KEY (student_id, course_id, attendance_date), " +
        "FOREIGN KEY (student_id) REFERENCES student(student_id), " +
        "FOREIGN KEY (course_id) REFERENCES course(course_id)" +
        ")";

    String createFees = "CREATE TABLE IF NOT EXISTS fees (" +
        "fee_id INT PRIMARY KEY, " +
        "student_id INT, " +
        "amount DECIMAL(10,2), " +
        "payment_date DATE, " +
        "status VARCHAR(10), " +
        "FOREIGN KEY (student_id) REFERENCES student(student_id)" +
        ")";

        try (Connection con = DBConnection.getConnection()) {
        createTable(con, createDepartment);
        createTable(con, createStudent);
            createTable(con, createFaculty);
        createTable(con, createCourse);
        createTable(con, createEnrollment);
        createTable(con, createTeaches);
        createTable(con, createExam);
        createTable(con, createResult);
        createTable(con, createAttendance);
        createTable(con, createFees);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    null,
                    "Database initialization failed: " + ex.getMessage(),
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private static void createTable(Connection con, String sql) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.execute();
        }
    }
}

