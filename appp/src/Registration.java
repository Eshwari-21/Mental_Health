import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.JOptionPane;

public class Registration extends Frame {

    private TextField usernameField, passwordField, confirmPasswordField;

    public Registration() {
        setTitle("User Registration");
        setSize(550, 400);
        setLayout(new GridLayout(5, 2, 15, 15));
        setBackground(new Color(245, 245, 245));

        add(new Label("Username:"));
        usernameField = new TextField();
        add(usernameField);

        add(new Label("Password:"));
        passwordField = new TextField();
        passwordField.setEchoChar('*');
        add(passwordField);

        add(new Label("Confirm Password:"));
        confirmPasswordField = new TextField();
        confirmPasswordField.setEchoChar('*');
        add(confirmPasswordField);

        Button registerButton = new Button("Register");
        registerButton.addActionListener(e -> registerUser());
        add(registerButton);

        Button loginButton = new Button("Back to Login");
        loginButton.addActionListener(e -> {
            new LoginForm();
            dispose();
        });
        add(loginButton);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }
    private void registerUser() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();

        if (username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        if (!password.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Passwords do not match!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();

            String checkQuery = "SELECT * FROM users WHERE username=?";
            PreparedStatement checkStmt = con.prepareStatement(checkQuery);
            checkStmt.setString(1, username);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Username already exists!");
                return;
            }

            String insertQuery = "INSERT INTO users (username, password) VALUES (?, ?)";
            PreparedStatement pst = con.prepareStatement(insertQuery);
            pst.setString(1, username);
            pst.setString(2, password);

            int rows = pst.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Registration Successful!");
                new LoginForm();
                dispose();
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Registration Failed: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}