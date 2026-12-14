/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package codebreak.ui;

/**
 *
 * @author drishti
 */



import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class QuestionDAO {

    public static boolean saveQuestion(
            int levelId,
            String difficulty,
            String question,
            String optionA,
            String optionB,
            String optionC,
            String optionD,
            String correctAnswer,
            String hint) {

        String sql = "INSERT INTO questions "
                + "(level_id, difficulty, question, option_a, "
                + "option_b, option_c, option_d, correct_answer, "
                + "hint, created_by) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, 'AI')";

        try (Connection con =
                     AIQuestionConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, levelId);
            ps.setString(2, difficulty);
            ps.setString(3, question);
            ps.setString(4, optionA);
            ps.setString(5, optionB);
            ps.setString(6, optionC);
            ps.setString(7, optionD);
            ps.setString(8, correctAnswer);
            ps.setString(9, hint);

            ps.executeUpdate();

            System.out.println("AI QUESTION SAVED!");
            return true;

        } catch (SQLException e) {

            System.out.println("QUESTION SAVE FAILED!");
            e.printStackTrace();

            return false;
        }
    }
}
