
package codebreak.ui;

import java.awt.*;
import javax.swing.*;

public class PasswordPuzzleFrame1 extends JFrame {

    private JRadioButton optionA, optionB, optionC, optionD;
    private JLabel resultLabel;
    private JButton submitButton;

    private final Color bgColor = new Color(16, 9, 29);
    private final Color purple = new Color(115, 35, 180);

    public PasswordPuzzleFrame1() {

        setTitle("CODEBREAK - Puzzle 1");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(bgColor);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;

        // HEADING
        JLabel heading = new JLabel("PUZZLE 1: PASSWORD SECURITY");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setForeground(Color.WHITE);

        gbc.gridy = 0;
        gbc.insets = new Insets(25, 10, 45, 10);
        panel.add(heading, gbc);

        // QUESTION
        JLabel question = new JLabel(
                "Which of these is the strongest password?"
        );

        question.setFont(new Font("Segoe UI", Font.BOLD, 21));
        question.setForeground(Color.WHITE);

        gbc.gridy = 1;
        gbc.insets = new Insets(10, 10, 20, 10);
        panel.add(question, gbc);

        // HINT
        JLabel hint = new JLabel(
                "Hint: A strong password uses letters, numbers and symbols."
        );

        hint.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        hint.setForeground(Color.CYAN);

        gbc.gridy = 2;
        gbc.insets = new Insets(0, 10, 55, 10);
        panel.add(hint, gbc);

        // OPTIONS
        optionA = createOption("A. 12345678");
        optionB = createOption("B. password123");
        optionC = createOption("C. R!ver#Moon72");
        optionD = createOption("D. hey123");

        ButtonGroup group = new ButtonGroup();

        group.add(optionA);
        group.add(optionB);
        group.add(optionC);
        group.add(optionD);

        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.ipadx = 100;

        gbc.gridy = 3;
        gbc.insets = new Insets(8, 10, 8, 10);
        panel.add(optionA, gbc);

        gbc.gridy = 4;
        panel.add(optionB, gbc);

        gbc.gridy = 5;
        panel.add(optionC, gbc);

        gbc.gridy = 6;
        panel.add(optionD, gbc);

        gbc.fill = GridBagConstraints.NONE;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.ipadx = 0;

        // SUBMIT BUTTON
        submitButton = new JButton("SUBMIT ANSWER");

        submitButton.setPreferredSize(new Dimension(280, 55));
        submitButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        submitButton.setBackground(purple);
        submitButton.setForeground(Color.WHITE);
        submitButton.setFocusPainted(false);
        submitButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        gbc.gridy = 7;
        gbc.insets = new Insets(35, 10, 15, 10);
        panel.add(submitButton, gbc);

        // RESULT LABEL
        resultLabel = new JLabel(" ");

        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 8;
        gbc.insets = new Insets(10, 10, 20, 10);
        panel.add(resultLabel, gbc);

        submitButton.addActionListener(e -> checkAnswer());

        setContentPane(panel);

        // FULL SCREEN / MAXIMIZED
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(false);

        setLocationRelativeTo(null);
    }

    private JRadioButton createOption(String text) {

        JRadioButton option = new JRadioButton(text);

        option.setPreferredSize(new Dimension(430, 48));
        option.setFont(new Font("Segoe UI", Font.BOLD, 19));
        option.setForeground(Color.WHITE);
        option.setBackground(bgColor);
        option.setFocusPainted(false);
        option.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        return option;
    }

    private void checkAnswer() {

        if (optionA.isSelected() || optionB.isSelected()
                || optionC.isSelected() || optionD.isSelected()) {

            boolean correct = optionC.isSelected();

            submitButton.setEnabled(false);

            optionA.setEnabled(false);
            optionB.setEnabled(false);
            optionC.setEnabled(false);
            optionD.setEnabled(false);

            if (correct) {

                Level1Progress.addCorrectAnswer();

                resultLabel.setText(
                        "Correct! Puzzle 1 completed."
                );

                resultLabel.setForeground(Color.GREEN);

            } else {

                resultLabel.setText(
                        "Incorrect! Correct answer: C."
                );

                resultLabel.setForeground(Color.RED);
            }

            Timer timer = new Timer(1500, e -> {

                NumberPatternPuzzleFrame1 puzzle2 =
                        new NumberPatternPuzzleFrame1();

                puzzle2.setExtendedState(JFrame.MAXIMIZED_BOTH);
                puzzle2.setVisible(true);

                dispose();
            });

            timer.setRepeats(false);
            timer.start();

        } else {

            resultLabel.setText(
                    "Please select an option first."
            );

            resultLabel.setForeground(Color.YELLOW);
        }
    }
}
