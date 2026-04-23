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
 * Form for inserting result records.
 */
public class AddMarksFrame extends JFrame {
    private final JTextField resultIdField = new JTextField();
    private final JTextField studentIdField = new JTextField();
    private final JTextField examIdField = new JTextField();
    private final JTextField marksField = new JTextField();
    private final JTextField gradeField = new JTextField();

    public AddMarksFrame() {
        setTitle("Add Result");
        setSize(500, 310);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(6, 2, 8, 8));
        form.add(new JLabel("Result ID:"));
        form.add(resultIdField);
        form.add(new JLabel("Student ID:"));
        form.add(studentIdField);
        form.add(new JLabel("Exam ID:"));
        form.add(examIdField);
        form.add(new JLabel("Marks:"));
        form.add(marksField);
        form.add(new JLabel("Grade:"));
        form.add(gradeField);

        JButton addButton = new JButton("Save Result");
        addButton.addActionListener(e -> addMarks());

        form.add(new JLabel());
        form.add(addButton);
        add(form);
    }

    private void addMarks() {
        String resultIdText = resultIdField.getText().trim();
        String studentIdText = studentIdField.getText().trim();
        String examIdText = examIdField.getText().trim();
        String marksText = marksField.getText().trim();
        String grade = gradeField.getText().trim();

        if (resultIdText.isEmpty() || studentIdText.isEmpty() || examIdText.isEmpty() || marksText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Result ID, Student ID, Exam ID and Marks are required.");
            return;
        }

        int resultId;
        int studentId;
        int examId;
        int marks;

        try {
            resultId = Integer.parseInt(resultIdText);
            studentId = Integer.parseInt(studentIdText);
            examId = Integer.parseInt(examIdText);
            marks = Integer.parseInt(marksText);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Result ID, Student ID, Exam ID and Marks must be numeric.");
            return;
        }

        String sql = "INSERT INTO result(result_id, student_id, exam_id, marks, grade) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, resultId);
            ps.setInt(2, studentId);
            ps.setInt(3, examId);
            ps.setInt(4, marks);
            ps.setString(5, grade.isEmpty() ? null : grade);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "Result added successfully.");
            clearFields();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error adding result: " + ex.getMessage());
        }
    }

    private void clearFields() {
        resultIdField.setText("");
        studentIdField.setText("");
        examIdField.setText("");
        marksField.setText("");
        gradeField.setText("");
    }
}
