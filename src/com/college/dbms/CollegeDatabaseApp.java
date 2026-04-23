package com.college.dbms;

import com.college.dbms.db.DatabaseSetup;
import com.college.dbms.ui.MainMenuFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * Application entry point.
 */
public class CollegeDatabaseApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception ignored) {
                // Keep default look and feel if system one is unavailable.
            }

            // Ensure required tables exist before opening the dashboard.
            DatabaseSetup.initializeDatabase();
            new MainMenuFrame().setVisible(true);
        });
    }
}
