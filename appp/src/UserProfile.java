import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UserProfile extends Frame {

    public UserProfile(String username) {
        setTitle("User Dashboard & Profile");
        setSize(750, 500);
        setLayout(new GridLayout(10, 1, 8, 8));
        setBackground(new Color(245, 255, 250));

        add(new Label("Username: " + username));

        try {
            Connection con = DBConnection.getConnection();

            String latestQuery = "SELECT * FROM mood_scores WHERE username=? ORDER BY date DESC LIMIT 1";
            PreparedStatement latestStmt = con.prepareStatement(latestQuery);
            latestStmt.setString(1, username);
            ResultSet latestRs = latestStmt.executeQuery();

            if (latestRs.next()) {
                add(new Label("Latest Score: " + latestRs.getInt("score")));
                add(new Label("Condition: " + latestRs.getString("condition_level")));
                add(new Label("Recommendation: " + latestRs.getString("recommendation")));
                add(new Label("Assessment Date: " + latestRs.getTimestamp("date")));
            }

            add(new Label("Previous Assessments:"));

            String historyQuery = "SELECT score, condition_level, date FROM mood_scores WHERE username=? ORDER BY date DESC LIMIT 5";
            PreparedStatement historyStmt = con.prepareStatement(historyQuery);
            historyStmt.setString(1, username);
            ResultSet historyRs = historyStmt.executeQuery();

            while (historyRs.next()) {
                add(new Label(
                    "Score: " + historyRs.getInt("score") +
                    " | Condition: " + historyRs.getString("condition_level") +
                    " | Date: " + historyRs.getTimestamp("date")
                ));
            }

        } catch (SQLException ex) {
            ex.printStackTrace();
        }

        Button backButton = new Button("Back to Dashboard");
        backButton.addActionListener(e -> {
            new MainMenu(username);
            dispose();
        });
        add(backButton);

        setVisible(true);
    }
}