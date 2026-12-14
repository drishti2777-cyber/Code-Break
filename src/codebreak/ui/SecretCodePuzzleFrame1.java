
package codebreak.ui;

import java.awt.*;
import javax.swing.*;

public class SecretCodePuzzleFrame1 extends JFrame {

    private JRadioButton optionA, optionB, optionC, optionD;
    private JLabel resultLabel;
    private JButton submitButton;

    private final Color bgColor = new Color(16, 9, 29);
    private final Color purple = new Color(115, 35, 180);

    public SecretCodePuzzleFrame1() {

        setTitle("CODEBREAK - Puzzle 3");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(bgColor);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.insets = new Insets(9, 10, 9, 10);

        // HEADING
        JLabel heading = new JLabel("PUZZLE 3: SECRET CODE");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 32));
        heading.setForeground(Color.WHITE);

        gbc.gridy = 0;
        gbc.insets = new Insets(10, 10, 25, 10);
        panel.add(heading, gbc);

        // QUESTION
        JLabel question = new JLabel("Decode the secret message!");
        question.setFont(new Font("Segoe UI", Font.BOLD, 23));
        question.setForeground(Color.WHITE);

        gbc.gridy = 1;
        gbc.insets = new Insets(10, 10, 15, 10);
        panel.add(question, gbc);

        // SECRET CODE
        JLabel code = new JLabel("D   B   U");
        code.setFont(new Font("Segoe UI", Font.BOLD, 40));
        code.setForeground(Color.CYAN);

        gbc.gridy = 2;
        gbc.insets = new Insets(10, 10, 15, 10);
        panel.add(code, gbc);

        // HINT
        JLabel hint = new JLabel(
                "Hint: Each letter is shifted one step forward."
        );
        hint.setFont(new Font("Segoe UI", Font.PLAIN, 17));
        hint.setForeground(Color.CYAN);

        gbc.gridy = 3;
        gbc.insets = new Insets(5, 10, 20, 10);
        panel.add(hint, gbc);

        // OPTIONS
        optionA = createOption("A. BAT");
        optionB = createOption("B. CAT");
        optionC = createOption("C. CAR");
        optionD = createOption("D. DOG");

        ButtonGroup group = new ButtonGroup();
        group.add(optionA);
        group.add(optionB);
        group.add(optionC);
        group.add(optionD);

        gbc.anchor = GridBagConstraints.WEST;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.ipadx = 100;
        gbc.insets = new Insets(7, 10, 7, 10);

        gbc.gridy = 4;
        panel.add(optionA, gbc);

        gbc.gridy = 5;
        panel.add(optionB, gbc);

        gbc.gridy = 6;
        panel.add(optionC, gbc);

        gbc.gridy = 7;
        panel.add(optionD, gbc);

        // SUBMIT BUTTON
        submitButton = new JButton("SUBMIT ANSWER");
        submitButton.setFont(new Font("Segoe UI", Font.BOLD, 19));
        submitButton.setForeground(Color.WHITE);
        submitButton.setBackground(purple);
        submitButton.setFocusPainted(false);
        submitButton.setPreferredSize(new Dimension(260, 52));

        gbc.gridy = 8;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.ipadx = 0;
        gbc.insets = new Insets(20, 10, 12, 10);

        panel.add(submitButton, gbc);

        // RESULT LABEL
        resultLabel = new JLabel("");
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 19));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 9;
        gbc.insets = new Insets(10, 10, 10, 10);
        panel.add(resultLabel, gbc);

        submitButton.addActionListener(e -> checkAnswer());

        setContentPane(panel);

        // FULL SCREEN
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private JRadioButton createOption(String text) {

        JRadioButton option = new JRadioButton(text);

        option.setFont(new Font("Segoe UI", Font.BOLD, 20));
        option.setForeground(Color.WHITE);
        option.setBackground(bgColor);
        option.setFocusPainted(false);
        option.setPreferredSize(new Dimension(430, 48));

        return option;
    }

    private void checkAnswer() {

        if (!optionA.isSelected() && !optionB.isSelected()
                && !optionC.isSelected() && !optionD.isSelected()) {

            resultLabel.setText("Please select an option first.");
            resultLabel.setForeground(Color.YELLOW);
            return;
        }

        boolean correct = optionB.isSelected();

        submitButton.setEnabled(false);

        optionA.setEnabled(false);
        optionB.setEnabled(false);
        optionC.setEnabled(false);
        optionD.setEnabled(false);

        if (correct) {

            Level1Progress.addCorrectAnswer();

            resultLabel.setText("Correct! You cracked the secret code.");
            resultLabel.setForeground(Color.GREEN);

        } else {

            resultLabel.setText("Incorrect! Correct answer: B (CAT).");
            resultLabel.setForeground(Color.RED);
    }

        Timer timer = new Timer(1500, e -> {

            LevelCompletedFrame1 completed =
                    new LevelCompletedFrame1();

            completed.setExtendedState(JFrame.MAXIMIZED_BOTH);
            completed.setVisible(true);

            dispose();
        });

        timer.setRepeats(false);
        timer.start();
    }
}
