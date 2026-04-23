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
 * Form for inserting faculty records.
 */
public class AddFacultyFrame extends JFrame {
    private final JTextField facultyIdField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField emailField = new JTextField();
    private final JTextField phoneField = new JTextField();
    private final JTextField departmentIdField = new JTextField();

    public AddFacultyFrame() {
        setTitle("Add Faculty");
        setSize(500, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(6, 2, 8, 8));
        form.add(new JLabel("Faculty ID:"));
        form.add(facultyIdField);
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("Email:"));
        form.add(emailField);
        form.add(new JLabel("Phone:"));
        form.add(phoneField);
        form.add(new JLabel("Department ID:"));
        form.add(departmentIdField);

        JButton addButton = new JButton("Save Faculty");
        addButton.addActionListener(e -> addFaculty());

        form.add(new JLabel());
        form.add(addButton);
        add(form);
    }

    private void addFaculty() {
        String facultyIdText = facultyIdField.getText().trim();
        String name = nameField.getText().trim();
        String email = emailField.getText().trim();
        String phone = phoneField.getText().trim();
        String departmentIdText = departmentIdField.getText().trim();

        if (facultyIdText.isEmpty() || name.isEmpty() || departmentIdText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Faculty ID, Name and Department ID are required.");
            return;
        }

        int facultyId;
        int departmentId;

        try {
            facultyId = Integer.parseInt(facultyIdText);
            departmentId = Integer.parseInt(departmentIdText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Faculty ID and Department ID must be valid numbers.");
            return;
        }

        String sql = "INSERT INTO faculty(faculty_id, name, email, phone, department_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, facultyId);
            ps.setString(2, name);
            ps.setString(3, email.isEmpty() ? null : email);
            ps.setString(4, phone.isEmpty() ? null : phone);
            ps.setInt(5, departmentId);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Faculty added successfully.");
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error adding faculty: " + ex.getMessage());
        }
    }

    private void clearFields() {
        facultyIdField.setText("");
        nameField.setText("");
        emailField.setText("");
        phoneField.setText("");
        departmentIdField.setText("");
    }
}

