import java.awt.*;
import java.awt.event.*;

public class App extends Frame {

    public App() {
        setTitle("Mental Health Wellness System");
        setSize(600, 400);
        setLayout(new BorderLayout());
        setBackground(new Color(230, 240, 255));

        Label title = new Label("Mental Health Wellness Monitoring System", Label.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 24));
        add(title, BorderLayout.NORTH);

        Panel centerPanel = new Panel();
        centerPanel.setLayout(new GridLayout(2, 1, 20, 20));

        Button registerButton = new Button("Register");
        registerButton.setFont(new Font("Arial", Font.BOLD, 18));
        registerButton.addActionListener(e -> new Registration());
        centerPanel.add(registerButton);

        Button loginButton = new Button("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 18));
        loginButton.addActionListener(e -> new LoginForm());
        centerPanel.add(loginButton);

        add(centerPanel, BorderLayout.CENTER);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new App();
    }
}