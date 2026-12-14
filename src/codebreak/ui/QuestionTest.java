/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package codebreak.ui;

/**
 *
 * @author drishti
 */



public class QuestionTest {

    public static void main(String[] args) {

        boolean saved = QuestionDAO.saveQuestion(
                1,
                "Easy",
                "Find the next number: 2, 4, 8, 16, ?",
                "24",
                "32",
                "30",
                "36",
                "32",
                "Each number is multiplied by 2."
        );

        if (saved) {
            System.out.println("QUESTION SAVED SUCCESSFULLY!");
        } else {
            System.out.println("QUESTION NOT SAVED!");
        }
    }
}
