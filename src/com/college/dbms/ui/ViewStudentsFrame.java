package com.college.dbms.ui;

import com.college.dbms.db.DBConnection;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import java.awt.BorderLayout;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Shows all student records in a JTable.
 */
public class ViewStudentsFrame extends JFrame {
    private final DefaultTableModel model = new DefaultTableModel(
        new String[]{"Student ID", "Name", "DOB", "Gender", "Address", "Department ID"}, 0
    );
    private final JTable table = new JTable(model);

    public ViewStudentsFrame() {
        setTitle("View Students");
        setSize(700, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> loadStudents());

        add(refreshButton, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadStudents();
    }

    private void loadStudents() {
        model.setRowCount(0);
        String sql = "SELECT student_id, name, dob, gender, address, department_id FROM student ORDER BY student_id";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("student_id"),
                        rs.getString("name"),
                        rs.getDate("dob"),
                        rs.getString("gender"),
                        rs.getString("address"),
                        rs.getInt("department_id")
                });
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Error loading students: " + ex.getMessage());
        }
    }
}

