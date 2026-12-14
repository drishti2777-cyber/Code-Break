
package codebreak.ui;

import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.*;

public class EntryChamberPanel extends JPanel {

    private Image backgroundImage;

    private JLabel heading;
    private JTextArea instructions;
    private JButton startButton;

    public EntryChamberPanel() {

        setLayout(null);
        setBackground(new Color(16, 9, 29));

        // Load background image
        try {
            URL imageURL = getClass().getResource("/codebreak/ui/Escape.jpg");

            if (imageURL != null) {
                backgroundImage = ImageIO.read(imageURL);
                System.out.println("Background loaded!");
            } else {
                System.out.println("Escape.jpg not found!");
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        // Heading
        heading = new JLabel("WELCOME, OPERATOR!");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 38));
        heading.setForeground(Color.WHITE);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        add(heading);

        // Mission instructions
        instructions = new JTextArea(
            "MISSION: THE ENTRY CHAMBER\n\n" +
            "You are trapped inside a mysterious digital chamber.\n" +
            "Your mission is to solve three challenging puzzles\n" +
            "to unlock the final exit door.\n\n" +
            "Use your logic, observation and coding skills.\n" +
            "Every clue matters. Think carefully, Operator!"
        );

        instructions.setFont(new Font("Segoe UI", Font.PLAIN, 19));
        instructions.setForeground(Color.WHITE);
        instructions.setBackground(new Color(10, 10, 30, 190));
        instructions.setOpaque(true);
        instructions.setEditable(false);
        instructions.setFocusable(false);
        instructions.setLineWrap(true);
        instructions.setWrapStyleWord(true);
        instructions.setMargin(new Insets(20, 20, 20, 20));
        add(instructions);

        // Start Mission button
        startButton = new JButton("START MISSION");
        startButton.setFont(new Font("Segoe UI", Font.BOLD, 20));
        startButton.setForeground(Color.WHITE);
        startButton.setBackground(new Color(115, 35, 180));
        startButton.setFocusPainted(false);
        startButton.setBorder(BorderFactory.createLineBorder(
            new Color(0, 230, 255), 2
        ));
        startButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

        startButton.addActionListener(e -> {
    Level1Progress.resetScore();

    PasswordPuzzleFrame1 puzzle = new PasswordPuzzleFrame1();
    puzzle.setVisible(true);

    SwingUtilities.getWindowAncestor(this).dispose();
});
        
        Level1Progress.resetScore();

        add(startButton);
    }

    @Override
    public void doLayout() {

        int w = getWidth();
        int h = getHeight();

        heading.setBounds(w / 2 - 350, h / 2 - 220, 700, 60);

        instructions.setBounds(
            w / 2 - 340, h / 2 - 130, 680, 240
        );

        startButton.setBounds(
            w / 2 - 130, h / 2 + 140, 260, 60
        );
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (backgroundImage != null) {
            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR
            );

            g2.drawImage(
                backgroundImage, 0, 0,
                getWidth(), getHeight(), this
            );

            g2.dispose();
        }
    }
}
