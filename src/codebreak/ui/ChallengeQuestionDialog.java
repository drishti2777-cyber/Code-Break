
package codebreak.ui;

import java.awt.*;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class ChallengeQuestionDialog extends JDialog {

    private boolean solved = false;

    private final Color BG_DARK =
            new Color(14, 18, 42);

    private final Color PANEL_BG =
            new Color(22, 28, 62);

    private final Color NEON_CYAN =
            new Color(0, 229, 255);

    private final Color NEON_PURPLE =
            new Color(168, 85, 247);

    public ChallengeQuestionDialog(
            Frame owner,
            String fileCode,
            String title,
            String questionText,
            String expectedAnswer
    ) {

        super(
                owner,
                "Evidence File " + fileCode + " — " + title,
                true
        );

        setSize(560, 340);
        setMinimumSize(new Dimension(500, 300));
        setLocationRelativeTo(owner);
        setResizable(false);

        setDefaultCloseOperation(
                JDialog.DISPOSE_ON_CLOSE
        );

        // ROOT PANEL

        JPanel root = new JPanel(
                new BorderLayout(14, 14)
        );

        root.setBackground(BG_DARK);

        root.setBorder(
                new EmptyBorder(20, 20, 20, 20)
        );

        // HEADER

        JLabel header = new JLabel(
                "FILE " + fileCode + " // " + title
        );

        header.setFont(
                new Font("Monospaced", Font.BOLD, 17)
        );

        header.setForeground(NEON_CYAN);

        header.setBorder(
                new EmptyBorder(0, 0, 8, 0)
        );

        root.add(
                header,
                BorderLayout.NORTH
        );

        // QUESTION AREA

        JTextArea questionArea = new JTextArea(
                questionText
        );

        questionArea.setEditable(false);
        questionArea.setFocusable(false);
        questionArea.setLineWrap(true);
        questionArea.setWrapStyleWord(true);

        questionArea.setBackground(PANEL_BG);
        questionArea.setForeground(Color.WHITE);

        questionArea.setFont(
                new Font("SansSerif", Font.PLAIN, 15)
        );

        questionArea.setBorder(
                new EmptyBorder(14, 14, 14, 14)
        );

        JScrollPane scrollPane = new JScrollPane(
                questionArea
        );

        scrollPane.setBorder(
                BorderFactory.createLineBorder(
                        NEON_PURPLE,
                        2
                )
        );

        root.add(
                scrollPane,
                BorderLayout.CENTER
        );

        // BOTTOM PANEL

        JPanel bottom = new JPanel(
                new BorderLayout(10, 10)
        );

        bottom.setOpaque(false);

        // ANSWER FIELD

        JTextField answerField = new JTextField();

        answerField.setFont(
                new Font("Monospaced", Font.PLAIN, 15)
        );

        answerField.setForeground(Color.WHITE);
        answerField.setBackground(PANEL_BG);

        answerField.setCaretColor(NEON_CYAN);

        answerField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                NEON_CYAN,
                                1
                        ),
                        new EmptyBorder(9, 10, 9, 10)
                )
        );

        bottom.add(
                answerField,
                BorderLayout.CENTER
        );

        // SUBMIT BUTTON

        JButton submitBtn = new JButton(
                "SUBMIT ANSWER"
        );

        submitBtn.setFont(
                new Font("Monospaced", Font.BOLD, 13)
        );

        submitBtn.setForeground(Color.WHITE);

        submitBtn.setBackground(
                new Color(35, 24, 75)
        );

        submitBtn.setFocusPainted(false);

        submitBtn.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                NEON_PURPLE,
                                2
                        ),
                        new EmptyBorder(
                                10, 14, 10, 14
                        )
                )
        );

        submitBtn.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );

        bottom.add(
                submitBtn,
                BorderLayout.EAST
        );

        // ANSWER CHECKING

        submitBtn.addActionListener(e -> {

            String userAns = answerField
                    .getText()
                    .trim();

            if (userAns.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please enter your answer!",
                        "Missing Answer",
                        JOptionPane.WARNING_MESSAGE
                );

                return;
            }

            if (userAns.equalsIgnoreCase(
                    expectedAnswer.trim()
            )) {

                solved = true;

                JOptionPane.showMessageDialog(
                        this,
                        "ACCESS GRANTED!\n\n"
                        + "+100 XP AWARDED!",
                        "SUCCESS",
                        JOptionPane.INFORMATION_MESSAGE
                );

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "INCORRECT ANSWER!\n\n"
                        + "Try again. No XP awarded.",
                        "ACCESS DENIED",
                        JOptionPane.WARNING_MESSAGE
                );

                answerField.setText("");
                answerField.requestFocusInWindow();
            }
        });

        // ENTER KEY ALSO SUBMITS

        answerField.addActionListener(
                e -> submitBtn.doClick()
        );

        root.add(
                bottom,
                BorderLayout.SOUTH
        );

        setContentPane(root);

        getRootPane().setDefaultButton(submitBtn);

        SwingUtilities.invokeLater(
                answerField::requestFocusInWindow
        );
    }

    // CHECK WHETHER PUZZLE WAS SOLVED

    public boolean isSolved() {

        return solved;
    }
}
