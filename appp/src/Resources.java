import java.awt.*;
import java.awt.event.*;
import java.net.URI;

public class Resources extends Frame {

    public Resources(String username, int score) {
        setTitle("Mental Health Resources");
        setSize(650, 450);
        setLayout(new GridLayout(6, 1, 10, 10));
        setBackground(new Color(240, 248, 255));

        add(new Label("Resources for " + username, Label.CENTER));

        Button musicButton = new Button("Relaxing Music");
        musicButton.addActionListener(e -> openLink("https://youtu.be/1ZYbU82GVz4"));
        add(musicButton);

        Button meditationButton = new Button("Meditation Guide");
        meditationButton.addActionListener(e -> openLink("https://www.headspace.com/meditation/meditation-for-beginners"));
        add(meditationButton);

        Button storiesButton = new Button("Inspirational Stories");
        storiesButton.addActionListener(e -> openLink("https://www.goalcast.com/category/inspirational-stories/"));
        add(storiesButton);

        Button supportButton = new Button("Mental Wellness Support");
        supportButton.addActionListener(e -> openLink("https://www.who.int/teams/mental-health-and-substance-use"));
        add(supportButton);

        Button backButton = new Button("Back to Dashboard");
        backButton.addActionListener(e -> {
            new MainMenu(username);
            dispose();
        });
        add(backButton);

        setVisible(true);
    }

    private void openLink(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }
}