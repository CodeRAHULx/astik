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
 * Form for inserting student records.
 */
public class AddStudentFrame extends JFrame {
    private final JTextField studentIdField = new JTextField();
    private final JTextField nameField = new JTextField();
    private final JTextField dobField = new JTextField();
    private final JTextField genderField = new JTextField();
    private final JTextField addressField = new JTextField();
    private final JTextField departmentIdField = new JTextField();

    public AddStudentFrame() {
        setTitle("Add Student");
        setSize(520, 340);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(7, 2, 8, 8));
        form.add(new JLabel("Student ID:"));
        form.add(studentIdField);
        form.add(new JLabel("Name:"));
        form.add(nameField);
        form.add(new JLabel("DOB (YYYY-MM-DD):"));
        form.add(dobField);
        form.add(new JLabel("Gender:"));
        form.add(genderField);
        form.add(new JLabel("Address:"));
        form.add(addressField);
        form.add(new JLabel("Department ID:"));
        form.add(departmentIdField);

        JButton addButton = new JButton("Save Student");
        addButton.addActionListener(e -> addStudent());

        form.add(new JLabel());
        form.add(addButton);
        add(form);
    }

    private void addStudent() {
        String studentIdText = studentIdField.getText().trim();
        String name = nameField.getText().trim();
        String dobText = dobField.getText().trim();
        String gender = genderField.getText().trim();
        String address = addressField.getText().trim();
        String departmentIdText = departmentIdField.getText().trim();

        if (studentIdText.isEmpty() || name.isEmpty() || dobText.isEmpty() || departmentIdText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Student ID, Name, DOB and Department ID are required.");
            return;
        }

        int studentId;
        int departmentId;
        java.sql.Date dob;

        try {
            studentId = Integer.parseInt(studentIdText);
            departmentId = Integer.parseInt(departmentIdText);
            dob = java.sql.Date.valueOf(dobText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Student ID and Department ID must be valid numbers.");
            return;
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "DOB must be in YYYY-MM-DD format.");
            return;
        }

        String sql = "INSERT INTO student(student_id, name, dob, gender, address, department_id) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            ps.setString(2, name);
            ps.setDate(3, dob);
            ps.setString(4, gender.isEmpty() ? null : gender);
            ps.setString(5, address.isEmpty() ? null : address);
            ps.setInt(6, departmentId);
            ps.executeUpdate();
            JOptionPane.showMessageDialog(this, "Student added successfully.");
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error adding student: " + ex.getMessage());
        }
    }

    private void clearFields() {
        studentIdField.setText("");
        nameField.setText("");
        dobField.setText("");
        genderField.setText("");
        addressField.setText("");
        departmentIdField.setText("");
    }
}

