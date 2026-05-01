import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import javax.swing.JOptionPane;

public class LoginForm extends Frame {

    private TextField usernameField, passwordField;

    public LoginForm() {
        setTitle("Login");
        setSize(500, 320);
        setLayout(new GridLayout(4, 2, 15, 15));
        setBackground(new Color(235, 245, 255));

        add(new Label("Username:"));
        usernameField = new TextField();
        add(usernameField);

        add(new Label("Password:"));
        passwordField = new TextField();
        passwordField.setEchoChar('*');
        add(passwordField);

        Button loginButton = new Button("Login");
        loginButton.addActionListener(e -> loginUser());
        add(loginButton);

        Button registerButton = new Button("Register");
        registerButton.addActionListener(e -> {
            new Registration();
            dispose();
        });
        add(registerButton);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    private void loginUser() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText().trim();

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "All fields are required!");
            return;
        }

        try {
            Connection con = DBConnection.getConnection();
            String query = "SELECT * FROM users WHERE username=? AND password=?";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, username);
            pst.setString(2, password);

            ResultSet rs = pst.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Login Successful!");
                new MainMenu(username);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials! Register first.");
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Login Failed: " + ex.getMessage());
            ex.printStackTrace();
        }
    }
}