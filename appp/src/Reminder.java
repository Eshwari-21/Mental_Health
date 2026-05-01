import java.awt.*;

public class Reminder extends Frame {

    public Reminder(String username, int score) {
        setTitle("Daily Wellness Reminder");
        setSize(600, 250);
        setLayout(new GridLayout(6, 1));
        setBackground(new Color(255, 245, 245));

        add(new Label("Daily Wellness Plan for " + username, Label.CENTER));
        add(new Label("• Morning Yoga or Stretching"));
        add(new Label("• 10 Minutes Meditation"));
        add(new Label("• Drink Water Regularly"));
        add(new Label("• Sleep 7-8 Hours"));
        add(new Label("• Practice Positive Thinking"));

        setVisible(true);
    }
}