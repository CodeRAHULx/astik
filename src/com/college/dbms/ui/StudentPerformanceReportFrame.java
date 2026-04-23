package com.college.dbms.ui;

/**
 * Ready-made JOIN report for student exam performance.
 * Uses aliases so output is easier to understand in JTable.
 */
public class StudentPerformanceReportFrame extends QueryTableFrame {
    private static final String PERFORMANCE_SQL =
            "SELECT s.student_id AS StudentID, " +
                    "s.name AS StudentName, " +
                    "d.department_name AS Department, " +
                    "c.course_id AS CourseID, " +
                    "c.course_name AS CourseName, " +
                    "e.exam_id AS ExamID, " +
                    "e.type AS ExamType, " +
                    "r.marks AS Marks, " +
                    "r.grade AS Grade " +
            "FROM student s " +
            "JOIN department d ON s.department_id = d.department_id " +
            "JOIN result r ON s.student_id = r.student_id " +
            "JOIN exam e ON r.exam_id = e.exam_id " +
            "JOIN course c ON e.course_id = c.course_id " +
            "ORDER BY s.student_id, c.course_id, e.exam_id";

    public StudentPerformanceReportFrame() {
        super("Student Performance Report", PERFORMANCE_SQL);
    }
}

