import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;

public class MoodAssessment extends Frame {

    private String username;
    private int score = 0;
    private int currentQuestion = 0;
    private java.util.List<String> selectedQuestions;

    private String[] questionBank = {
        "How happy do you feel today? (1-5)",
        "How stressed are you today? (1-5)",
        "How well did you sleep? (1-5)",
        "How motivated are you today? (1-5)",
        "How socially connected do you feel? (1-5)",
        "How anxious do you feel? (1-5)",
        "How energetic are you? (1-5)",
        "How emotionally balanced are you? (1-5)",
        "How focused are you? (1-5)",
        "How often do you feel overwhelmed? (1-5)"
    };

    private Label questionLabel;
    private TextField answerField;

    public MoodAssessment(String username) {
        this.username = username;

        selectedQuestions = new ArrayList<>(Arrays.asList(questionBank));
        Collections.shuffle(selectedQuestions);
        selectedQuestions = selectedQuestions.subList(0, 7);

        setTitle("Dynamic Mood Assessment");
        setSize(700, 350);
        setLayout(new GridLayout(4, 1, 10, 10));
        setBackground(new Color(255, 250, 235));

        questionLabel = new Label(selectedQuestions.get(currentQuestion), Label.CENTER);
        questionLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(questionLabel);

        answerField = new TextField();
        add(answerField);

        Button nextButton = new Button("Next");
        nextButton.addActionListener(e -> processAnswer());
        add(nextButton);

        Button cancelButton = new Button("Cancel");
        cancelButton.addActionListener(e -> {
            new MainMenu(username);
            dispose();
        });
        add(cancelButton);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });

        setVisible(true);
    }

    private void processAnswer() {
        try {
            int answer = Integer.parseInt(answerField.getText().trim());

            if (answer < 1|| answer > 5) {
                JOptionPane.showMessageDialog(this, "Enter score between 1 and 5 only.");
                return;
            }

            score += answer;
            currentQuestion++;

            if (currentQuestion < selectedQuestions.size()) {
                questionLabel.setText(selectedQuestions.get(currentQuestion));
                answerField.setText("");
            } else {
                saveMoodScore();
                JOptionPane.showMessageDialog(this, "Assessment Complete!");
                new UserProfile(username);
                dispose();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter numeric input only.");
        }
    }

    private void saveMoodScore() {
        String recommendation;
        String condition;

        if (score <= 12) {
            condition = "Low Wellness";
            recommendation = "Practice meditation, yoga, calming music, and emotional support.";
        } else if (score <= 22) {
            condition = "Moderate Wellness";
            recommendation = "Maintain exercise, journaling, hydration, and sleep routine.";
        } else {
            condition = "Healthy Wellness";
            recommendation = "Continue positivity, productivity, and personal growth.";
        }

        try {
            Connection con = DBConnection.getConnection();
            String query = "INSERT INTO mood_scores (username, score, recommendation, condition_level) VALUES (?, ?, ?, ?)";
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, username);
            pst.setInt(2, score);
            pst.setString(3, recommendation);
            pst.setString(4, condition);
            pst.executeUpdate();

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }
}