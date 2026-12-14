
package codebreak.ui;

import java.awt.*;
import javax.swing.*;

public class LevelCompletedFrame1 extends JFrame {

    public LevelCompletedFrame1() {

        setTitle("CODEBREAK - Mission Accomplished");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setResizable(false);

        // GET LIVE SCORE
        int score = Level1Progress.correctAnswers;
        int percentage = (int) Math.round(score * 100.0 / 3);

        Level1Progress.completeLevel1();

        // DYNAMIC MESSAGES
        String mainHeading;
        String messageText;
        String descriptionText;
        String finalStatus;
        String achievementText;

        if (score == 3) {

            mainHeading = "MISSION ACCOMPLISHED";
            messageText = "EXCELLENT WORK, OPERATOR!";
            descriptionText = "You successfully escaped the Entry Chamber.";
            finalStatus = "SUCCESS";
            achievementText = "★  ACHIEVEMENT UNLOCKED: CODE BREAKER  ★";

        } else if (score == 2) {

            mainHeading = "MISSION ACCOMPLISHED";
            messageText = "GREAT EFFORT, OPERATOR!";
            descriptionText = "You completed the mission, but there is still room to improve.";
            finalStatus = "GOOD";
            achievementText = "★  ACHIEVEMENT UNLOCKED: SURVIVOR  ★";

        } else if (score == 1) {

            mainHeading = "MISSION COMPLETED";
            messageText = "KEEP PRACTISING, OPERATOR!";
            descriptionText = "You made a start! Improve your skills and try again.";
            finalStatus = "RETRY";
            achievementText = "★  KEEP GOING: EVERY PUZZLE COUNTS  ★";

        } else {

            mainHeading = "MISSION FAILED";
            messageText = "DON'T GIVE UP, OPERATOR!";
            descriptionText = "The Entry Chamber remains locked. Try the mission again.";
            finalStatus = "FAILED";
            achievementText = "★  YOUR NEXT ATTEMPT STARTS HERE  ★";
        }

        // MAIN BACKGROUND PANEL
        JPanel panel = new JPanel(new GridBagLayout()) {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                        RenderingHints.KEY_ANTIALIASING,
                        RenderingHints.VALUE_ANTIALIAS_ON
                );

                int w = getWidth();
                int h = getHeight();

                // Background gradient
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(9, 5, 25),
                        w, h, new Color(35, 8, 65)
                );

                g2.setPaint(gradient);
                g2.fillRect(0, 0, w, h);

                // Decorative neon circles
                g2.setColor(new Color(0, 220, 255, 35));
                g2.setStroke(new BasicStroke(2));

                g2.drawOval(-100, 100, 300, 300);
                g2.drawOval(w - 200, 350, 300, 300);

                // CENTRED MAIN CARD
                int cardWidth = 750;
                int cardHeight = 590;

                int cardX = (w - cardWidth) / 2;
                int cardY = (h - cardHeight) / 2;

                g2.setColor(new Color(0, 220, 255, 35));

                g2.fillRoundRect(
                        cardX, cardY,
                        cardWidth, cardHeight,
                        35, 35
                );

                g2.setColor(Color.CYAN);
                g2.setStroke(new BasicStroke(2));

                g2.drawRoundRect(
                        cardX, cardY,
                        cardWidth, cardHeight,
                        35, 35
                );

                // Bottom neon line
                g2.setColor(new Color(190, 50, 255));

                g2.fillRoundRect(
                        cardX + 155,
                        cardY + 575,
                        440, 3, 5, 5
                );

                g2.dispose();
            }
        };

        // CONTENT PANEL
        JPanel content = new JPanel(null);
        content.setPreferredSize(new Dimension(750, 590));
        content.setOpaque(false);

        // TROPHY
        JLabel trophy = new JLabel("🏆");
        trophy.setBounds(250, 15, 250, 100);
        trophy.setFont(new Font("Segoe UI Emoji", Font.PLAIN, 75));
        trophy.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(trophy);

        // MAIN HEADING
        JLabel heading = new JLabel(mainHeading);
        heading.setBounds(50, 125, 650, 55);
        heading.setFont(new Font("Segoe UI", Font.BOLD, 34));
        heading.setForeground(Color.CYAN);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(heading);

        // LEVEL NAME
        JLabel level = new JLabel("LEVEL 01  |  THE ENTRY CHAMBER");
        level.setBounds(50, 185, 650, 35);
        level.setFont(new Font("Segoe UI", Font.BOLD, 19));
        level.setForeground(Color.WHITE);
        level.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(level);

        // MESSAGE
        JLabel message = new JLabel(messageText);
        message.setBounds(50, 245, 650, 35);
        message.setFont(new Font("Segoe UI", Font.BOLD, 23));
        message.setForeground(new Color(210, 150, 255));
        message.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(message);

        // DESCRIPTION
        JLabel description = new JLabel(descriptionText);
        description.setBounds(30, 285, 690, 35);
        description.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        description.setForeground(Color.WHITE);
        description.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(description);

        // LIVE SCORE STATISTICS
        JPanel stats = new JPanel(new GridLayout(1, 3, 15, 0));
        stats.setBounds(80, 350, 590, 95);
        stats.setOpaque(false);

        stats.add(createStat(
                String.format("%02d / 03", score),
                "PUZZLES SOLVED"
        ));

        stats.add(createStat(
                percentage + "%",
                "MISSION PROGRESS"
        ));

        stats.add(createStat(
                finalStatus,
                "FINAL STATUS"
        ));

        content.add(stats);

        // ACHIEVEMENT
        JLabel achievement = new JLabel(achievementText);
        achievement.setBounds(40, 465, 670, 40);
        achievement.setFont(new Font("Segoe UI", Font.BOLD, 16));
        achievement.setForeground(new Color(255, 205, 70));
        achievement.setHorizontalAlignment(SwingConstants.CENTER);
        content.add(achievement);

        // NEXT LEVEL BUTTON
        JButton nextButton = new JButton("NEXT LEVEL  >>");

        nextButton.setBounds(215, 520, 320, 48);
        nextButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        nextButton.setForeground(Color.WHITE);
        nextButton.setBackground(new Color(105, 35, 170));
        nextButton.setFocusPainted(false);

        nextButton.setBorder(
                BorderFactory.createLineBorder(Color.CYAN, 2)
        );

        nextButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        nextButton.addActionListener(e -> {

    // Open Level Selection Page 2
    Openingpage2 levels = new Openingpage2();
    levels.setExtendedState(JFrame.MAXIMIZED_BOTH);
    levels.setVisible(true);

    // Close Level Completed Page
    dispose();
});

        content.add(nextButton);

        // ADD CONTENT AT CENTRE
        panel.add(content);

        setContentPane(panel);

        // FULL SCREEN
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
    }

    // STATISTICS BOX
    private JPanel createStat(String value, String title) {

        JPanel box = new JPanel(new GridLayout(2, 1));

        box.setBackground(new Color(30, 15, 55));

        box.setBorder(
                BorderFactory.createLineBorder(
                        new Color(150, 70, 230), 2
                )
        );

        JLabel valueLabel = new JLabel(value);
        valueLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 22)
        );
        valueLabel.setForeground(Color.CYAN);
        valueLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(
                new Font("Segoe UI", Font.BOLD, 11)
        );
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);

        box.add(valueLabel);
        box.add(titleLabel);

        return box;
    }
}
