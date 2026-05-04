package main;

import view.swing.LoginFrame;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 * The Main class serves as the entry point for the Application.
 */
public class Main {
    public static void main(String[] args) {
        
        // Use standard system look and feel for a cleaner UI
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Launch the Swing GUI
        SwingUtilities.invokeLater(() -> {
            LoginFrame loginFrame = new LoginFrame();
            loginFrame.setVisible(true);
        });
    }
}
