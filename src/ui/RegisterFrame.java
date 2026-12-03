package ui;

import dao.UserDAO;
import model.User;
import util.Validator;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

/** Registration screen for new users. */
public class RegisterFrame extends JFrame {

    private JTextField txtUsername, txtEmail;
    private JPasswordField txtPassword, txtConfirm;

    public RegisterFrame() {
        setTitle("Register New User");
        setSize(420, 340);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JLabel title = new JLabel("Create Account", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 15));
        form.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        form.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        form.add(txtUsername);
        form.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        form.add(txtEmail);
        form.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        form.add(txtPassword);
        form.add(new JLabel("Confirm Password:"));
        txtConfirm = new JPasswordField();
        form.add(txtConfirm);

        JButton btnRegister = new JButton("Register");
        JButton btnCancel = new JButton("Cancel");
        JPanel buttons = new JPanel();
        buttons.add(btnRegister);
        buttons.add(btnCancel);

        add(title, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);

        btnRegister.addActionListener(e -> doRegister());
        btnCancel.addActionListener(e -> dispose());
    }

    private void doRegister() {
        String username = txtUsername.getText().trim();
        String email = txtEmail.getText().trim();
        String password = new String(txtPassword.getPassword());
        String confirm = new String(txtConfirm.getPassword());

        // ---- validation ----
        if (Validator.isEmpty(username) || Validator.isEmpty(email)
                || Validator.isEmpty(password) || Validator.isEmpty(confirm)) {
            showWarning("All fields are mandatory.");
            return;
        }
        if (!Validator.isValidEmail(email)) {
            showWarning("Please enter a valid email address.");
            return;
        }
        if (password.length() < 6) {
            showWarning("Password must be at least 6 characters.");
            return;
        }
        if (!password.equals(confirm)) {
            showWarning("Password and Confirm Password do not match.");
            return;
        }

        // ---- save to database ----
        try {
            UserDAO dao = new UserDAO();
            if (dao.userExists(username, email)) {
                showWarning("Username or email already exists!");
                return;
            }
            if (dao.registerUser(new User(username, email, password))) {
                JOptionPane.showMessageDialog(this, "Registration successful! You can login now.");
                dispose();
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Database error: " + ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showWarning(String message) {
        JOptionPane.showMessageDialog(this, message, "Validation Error", JOptionPane.WARNING_MESSAGE);
    }
}
