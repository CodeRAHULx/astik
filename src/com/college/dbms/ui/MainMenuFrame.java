package com.college.dbms.ui;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.BorderLayout;

/**
 * Main navigation window.
 */
public class MainMenuFrame extends JFrame {
    public MainMenuFrame() {
        setTitle("Centralized College Database System - Dashboard");
        setSize(900, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JLabel title = new JLabel("Centralized College Database System", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));

        JPanel buttonPanel = new JPanel(new GridLayout(8, 2, 12, 12));

        JButton addStudentBtn = new JButton("Add Student");
        JButton addFacultyBtn = new JButton("Add Faculty");
        JButton addCourseBtn = new JButton("Add Course");
        JButton addResultBtn = new JButton("Add Result");

        JButton viewStudentsBtn = new JButton("View Students");
        JButton viewDepartmentsBtn = new JButton("View Departments");
        JButton viewFacultyBtn = new JButton("View Faculty");
        JButton viewCoursesBtn = new JButton("View Courses");
        JButton viewEnrollmentBtn = new JButton("View Enrollment");
        JButton viewTeachesBtn = new JButton("View Teaches");
        JButton viewExamsBtn = new JButton("View Exams");
        JButton viewResultsBtn = new JButton("View Results");
        JButton viewAttendanceBtn = new JButton("View Attendance");
        JButton viewFeesBtn = new JButton("View Fees");

        JButton joinedBtn = new JButton("Student Performance (JOIN)");
        JButton exitBtn = new JButton("Exit");

        addStudentBtn.addActionListener(e -> new AddStudentFrame().setVisible(true));
        addFacultyBtn.addActionListener(e -> new AddFacultyFrame().setVisible(true));
        addCourseBtn.addActionListener(e -> new AddCourseFrame().setVisible(true));
        addResultBtn.addActionListener(e -> new AddMarksFrame().setVisible(true));

        viewStudentsBtn.addActionListener(e -> new ViewStudentsFrame().setVisible(true));
        viewDepartmentsBtn.addActionListener(e -> new QueryTableFrame("Departments", "SELECT * FROM department ORDER BY department_id").setVisible(true));
        viewFacultyBtn.addActionListener(e -> new QueryTableFrame("Faculty", "SELECT * FROM faculty ORDER BY faculty_id").setVisible(true));
        viewCoursesBtn.addActionListener(e -> new QueryTableFrame("Courses", "SELECT * FROM course ORDER BY course_id").setVisible(true));
        viewEnrollmentBtn.addActionListener(e -> new QueryTableFrame("Enrollment", "SELECT * FROM enrollment ORDER BY enrollment_id").setVisible(true));
        viewTeachesBtn.addActionListener(e -> new QueryTableFrame("Teaches", "SELECT * FROM teaches ORDER BY faculty_id, course_id").setVisible(true));
        viewExamsBtn.addActionListener(e -> new QueryTableFrame("Exams", "SELECT * FROM exam ORDER BY exam_id").setVisible(true));
        viewResultsBtn.addActionListener(e -> new QueryTableFrame("Results", "SELECT * FROM result ORDER BY result_id").setVisible(true));
        viewAttendanceBtn.addActionListener(e -> new QueryTableFrame("Attendance", "SELECT * FROM attendance ORDER BY student_id, course_id, attendance_date").setVisible(true));
        viewFeesBtn.addActionListener(e -> new QueryTableFrame("Fees", "SELECT * FROM fees ORDER BY fee_id").setVisible(true));

        joinedBtn.addActionListener(e -> new StudentPerformanceReportFrame().setVisible(true));
        exitBtn.addActionListener(e -> dispose());

        buttonPanel.add(addStudentBtn);
        buttonPanel.add(addFacultyBtn);
        buttonPanel.add(addCourseBtn);
        buttonPanel.add(addResultBtn);
        buttonPanel.add(viewStudentsBtn);
        buttonPanel.add(viewDepartmentsBtn);
        buttonPanel.add(viewFacultyBtn);
        buttonPanel.add(viewCoursesBtn);
        buttonPanel.add(viewEnrollmentBtn);
        buttonPanel.add(viewTeachesBtn);
        buttonPanel.add(viewExamsBtn);
        buttonPanel.add(viewResultsBtn);
        buttonPanel.add(viewAttendanceBtn);
        buttonPanel.add(viewFeesBtn);
        buttonPanel.add(joinedBtn);
        buttonPanel.add(exitBtn);

        setLayout(new BorderLayout(10, 10));
        add(title, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
    }
}
