
package codebreak.ui;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Level1Progress {

    public static String currentUsername = "";

    // Current attempt score
    public static int correctAnswers = 0;

    // Latest Level 1 performance
    public static int level1Stars = 0;

    // Level 2 unlock status
    public static boolean level2Unlocked = false;

    // Reset only current attempt score
    public static void resetScore() {
        correctAnswers = 0;
    }

    // Add one point for every correct answer
    public static void addCorrectAnswer() {
        correctAnswers++;
    }

    // Save every completed attempt in database
    public static void completeLevel1() {

     level1Stars = Math.max(0, Math.min(3, correctAnswers));
        level2Unlocked = true;

        if (currentUsername == null || currentUsername.trim().isEmpty()) {
            System.out.println("Cannot save: User is not logged in.");
            return;
        }

        int percentage = (int) Math.round(correctAnswers * 100.0 / 3);

        String sql = "INSERT INTO level1_attempts "
                + "(username, score, stars, percentage) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                System.out.println("Database connection failed!");
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, currentUsername);
                pst.setInt(2, correctAnswers);
                pst.setInt(3, level1Stars);
                pst.setInt(4, percentage);

                pst.executeUpdate();

                System.out.println("Level 1 attempt saved successfully!");

            }

        } catch (SQLException e) {
            System.out.println("Error saving Level 1 attempt!");
            e.printStackTrace();
        }
    }

    // Load latest Level 1 attempt for logged-in user
    public static void loadLatestProgress() {

        if (currentUsername == null || currentUsername.trim().isEmpty()) {
            return;
        }

        String sql = "SELECT score, stars FROM level1_attempts "
                + "WHERE username = ? ORDER BY attempt_id DESC LIMIT 1";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return;
            }

            try (PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, currentUsername);

                try (ResultSet rs = pst.executeQuery()) {

                    if (rs.next()) {
                        level1Stars = rs.getInt("stars");
                        level2Unlocked = true;
                    } else {
                        level1Stars = 0;
                        level2Unlocked = false;
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error loading Level 1 progress!");
            e.printStackTrace();
        }
    }
}
