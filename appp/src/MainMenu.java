import java.awt.*;
import java.awt.event.*;

public class MainMenu extends Frame {

    private String username;

    public MainMenu(String username) {
        this.username = username;

        setTitle("User Dashboard");
        setSize(650, 500);
        setLayout(new GridLayout(7, 1, 12, 12));
        setBackground(new Color(220, 255, 245));

        Label welcome = new Label("Welcome, " + username, Label.CENTER);
        welcome.setFont(new Font("Arial", Font.BOLD, 22));
        add(welcome);

        Button moodButton = new Button("Take Dynamic Mood Assessment");
        moodButton.addActionListener(e -> {
            new MoodAssessment(username);
            dispose();
        });
        add(moodButton);

        Button profileButton = new Button("View Dashboard/Profile");
        profileButton.addActionListener(e -> {
            new UserProfile(username);
            dispose();
        });
        add(profileButton);

        Button resourcesButton = new Button("Mental Health Resources");
        resourcesButton.addActionListener(e -> new Resources(username, 0));
        add(resourcesButton);

        Button reminderButton = new Button("Daily Wellness Reminder");
        reminderButton.addActionListener(e -> new Reminder(username, 0));
        add(reminderButton);

        Button logoutButton = new Button("Logout");
        logoutButton.addActionListener(e -> {
            new LoginForm();
            dispose();
        });
        add(logoutButton);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                System.exit(0);
            }
        });

        setVisible(true);
    }
}