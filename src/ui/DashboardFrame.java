package ui;

import model.User;

import javax.swing.*;
import java.awt.*;

/** Main screen after login. Has the menu bar and switches between screens. */
public class DashboardFrame extends JFrame {

    private CardLayout cardLayout = new CardLayout();
    private JPanel centerPanel = new JPanel(cardLayout);
    private StudentPanel studentPanel = new StudentPanel();
    private SearchPanel searchPanel = new SearchPanel();

    public DashboardFrame(User user) {
        setTitle("Student Management System - Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ----- top: logged-in user info -----
        JLabel lblUser = new JLabel("  Logged in as: " + user.getUsername() + "  (" + user.getEmail() + ")");
        lblUser.setFont(new Font("Arial", Font.BOLD, 14));
        lblUser.setOpaque(true);
        lblUser.setBackground(new Color(220, 235, 250));
        lblUser.setBorder(BorderFactory.createEmptyBorder(8, 5, 8, 5));
        add(lblUser, BorderLayout.NORTH);

        // ----- center: welcome + student + search screens -----
        JLabel welcome = new JLabel("<html><center><h1>Welcome to Student Management System</h1>"
                + "<p>Use the menu bar above to add, update, delete or search students.</p></center></html>",
                JLabel.CENTER);
        centerPanel.add(welcome, "welcome");
        centerPanel.add(studentPanel, "student");
        centerPanel.add(searchPanel, "search");
        add(centerPanel, BorderLayout.CENTER);

        setJMenuBar(createMenuBar());
    }

    private JMenuBar createMenuBar() {
        JMenuBar menuBar = new JMenuBar();

        // File menu
        JMenu fileMenu = new JMenu("File");
        JMenuItem logoutItem = new JMenuItem("Logout");
        JMenuItem exitItem = new JMenuItem("Exit");
        fileMenu.add(logoutItem);
        fileMenu.add(exitItem);

        // Student menu
        JMenu studentMenu = new JMenu("Student");
        JMenuItem addStudentItem = new JMenuItem("Add Student");
        studentMenu.add(addStudentItem);

        // Search menu
        JMenu searchMenu = new JMenu("Search");
        JMenuItem searchItem = new JMenuItem("Search Student");
        searchMenu.add(searchItem);

        // Help menu
        JMenu helpMenu = new JMenu("Help");
        JMenuItem aboutItem = new JMenuItem("About Application");
        helpMenu.add(aboutItem);

        menuBar.add(fileMenu);
        menuBar.add(studentMenu);
        menuBar.add(searchMenu);
        menuBar.add(helpMenu);

        // ----- what each menu item does -----
        logoutItem.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this, "Do you want to logout?",
                    "Logout", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                new LoginFrame().setVisible(true);
                dispose();
            }
        });

        exitItem.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this, "Do you want to exit?",
                    "Exit", JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        });

        addStudentItem.addActionListener(e -> {
            studentPanel.loadTable();
            cardLayout.show(centerPanel, "student");
        });

        searchItem.addActionListener(e -> cardLayout.show(centerPanel, "search"));

        aboutItem.addActionListener(e -> JOptionPane.showMessageDialog(this,
                "Student Management System\nVersion 1.0\n\n"
                        + "Built with Java Swing and JDBC (MySQL).\n"
                        + "Features: Register, Login, Add/Update/Delete/Search students.",
                "About Application", JOptionPane.INFORMATION_MESSAGE));

        return menuBar;
    }
}
