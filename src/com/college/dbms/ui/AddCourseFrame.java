package com.college.dbms.ui;

import com.college.dbms.db.DBConnection;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 * Form for inserting course records.
 */
public class AddCourseFrame extends JFrame {
    private final JTextField courseIdField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField creditsField = new JTextField();
    private final JTextField departmentIdField = new JTextField();

    public AddCourseFrame() {
        setTitle("Add Course");
        setSize(500, 280);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(5, 2, 8, 8));
        form.add(new JLabel("Course ID:"));
        form.add(courseIdField);
        form.add(new JLabel("Course Name:"));
        form.add(nameField);
        form.add(new JLabel("Credits:"));
        form.add(creditsField);
        form.add(new JLabel("Department ID:"));
        form.add(departmentIdField);

        JButton addButton = new JButton("Save Course");
        addButton.addActionListener(e -> addCourse());

        form.add(new JLabel());
        form.add(addButton);
        add(form);
    }

    private void addCourse() {
        String courseIdText = courseIdField.getText().trim();
        String courseName = nameField.getText().trim();
        String creditsText = creditsField.getText().trim();
        String departmentIdText = departmentIdField.getText().trim();

        if (courseIdText.isEmpty() || courseName.isEmpty() || creditsText.isEmpty() || departmentIdText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Course ID, name, credits and Department ID are required.");
            return;
        }

        int courseId;
        int credits;
        int departmentId;

        try {
            courseId = Integer.parseInt(courseIdText);
            credits = Integer.parseInt(creditsText);
            departmentId = Integer.parseInt(departmentIdText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Course ID, Credits and Department ID must be valid numbers.");
            return;
        }

        String sql = "INSERT INTO course(course_id, course_name, credits, department_id) VALUES (?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, courseId);
            ps.setString(2, courseName);
            ps.setInt(3, credits);
            ps.setInt(4, departmentId);

            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Course added successfully.");
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error adding course: " + ex.getMessage());
        }
    }

    private void clearFields() {
        courseIdField.setText("");
        nameField.setText("");
        creditsField.setText("");
        departmentIdField.setText("");
    }
}

