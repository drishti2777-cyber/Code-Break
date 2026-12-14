
package codebreak.ui;

import java.awt.*;
import javax.swing.*;

public class NumberPatternPuzzleFrame1 extends JFrame {

    private JRadioButton optionA, optionB, optionC, optionD;
    private JLabel resultLabel;
    private JButton submitButton;

    private final Color bgColor = new Color(16, 9, 29);
    private final Color purple = new Color(115, 35, 180);

    public NumberPatternPuzzleFrame1() {

        setTitle("CODEBREAK - Puzzle 2");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(bgColor);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.anchor = GridBagConstraints.CENTER;

        // HEADING
        JLabel heading = new JLabel("PUZZLE 2: NUMBER PATTERN");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 30));
        heading.setForeground(Color.WHITE);

        gbc.gridy = 0;
        gbc.insets = new Insets(20, 10, 35, 10);
        panel.add(heading, gbc);

        // QUESTION
        JLabel question = new JLabel("Find the missing number:");
        question.setFont(new Font("Segoe UI", Font.BOLD, 21));
        question.setForeground(Color.WHITE);

        gbc.gridy = 1;
        gbc.insets = new Insets(10, 10, 20, 10);
        panel.add(question, gbc);

        // NUMBER SEQUENCE
        JLabel sequence = new JLabel("3, 8, 18, 38, 78, ?");
        sequence.setFont(new Font("Segoe UI", Font.BOLD, 25));
        sequence.setForeground(Color.CYAN);

        gbc.gridy = 2;
        gbc.insets = new Insets(5, 10, 20, 10);
        panel.add(sequence, gbc);

        // HINT
        JLabel hint = new JLabel(
                "Hint: Look carefully at the pattern."
        );
        hint.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        hint.setForeground(Color.CYAN);

        gbc.gridy = 3;
        gbc.insets = new Insets(5, 10, 40, 10);
        panel.add(hint, gbc);

        // OPTIONS
        optionA = createOption("A. 148");
        optionB = createOption("B. 156");
        optionC = createOption("C. 158");
        optionD = createOption("D. 168");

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
        submitButton.setPreferredSize(new Dimension(280, 55));
        submitButton.setFont(new Font("Segoe UI", Font.BOLD, 18));
        submitButton.setBackground(purple);
        submitButton.setForeground(Color.WHITE);
        submitButton.setFocusPainted(false);
        submitButton.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
        );

        gbc.gridx = 0;
        gbc.gridy = 8;
        gbc.anchor = GridBagConstraints.CENTER;
        gbc.fill = GridBagConstraints.NONE;
        gbc.ipadx = 0;
        gbc.insets = new Insets(30, 10, 15, 10);

        panel.add(submitButton, gbc);

        // RESULT
        resultLabel = new JLabel(" ");
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        resultLabel.setHorizontalAlignment(SwingConstants.CENTER);

        gbc.gridy = 9;
        gbc.insets = new Insets(10, 10, 20, 10);
        panel.add(resultLabel, gbc);

        submitButton.addActionListener(e -> checkAnswer());

        setContentPane(panel);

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

        if (!optionA.isSelected() && !optionB.isSelected()
                && !optionC.isSelected() && !optionD.isSelected()) {

            resultLabel.setText("Please select an option first.");
            resultLabel.setForeground(Color.YELLOW);
            return;
        }

        boolean correct = optionC.isSelected();

        submitButton.setEnabled(false);

        optionA.setEnabled(false);
        optionB.setEnabled(false);
        optionC.setEnabled(false);
        optionD.setEnabled(false);

        if (correct) {

            Level1Progress.addCorrectAnswer();

            resultLabel.setText("Correct! Puzzle 2 completed.");
            resultLabel.setForeground(Color.GREEN);

        } else {

            resultLabel.setText(
                    "Incorrect! Correct answer: C (158)."
            );
            resultLabel.setForeground(Color.RED);
        }

        Timer timer = new Timer(1500, e -> {

            SecretCodePuzzleFrame1 puzzle3 =
                    new SecretCodePuzzleFrame1();

            puzzle3.setExtendedState(JFrame.MAXIMIZED_BOTH);
            puzzle3.setVisible(true);

            dispose();
        });

        timer.setRepeats(false);
        timer.start();
    }
}
