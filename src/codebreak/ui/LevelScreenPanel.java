/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package codebreak.ui;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import javax.swing.*;
import javax.imageio.ImageIO;

public class LevelScreenPanel extends JPanel {

    private BufferedImage background;

    private final Color[] colors = {
        new Color(0, 225, 255),    // Cyan
        new Color(0, 255, 150),    // Green
        new Color(255, 0, 220),    // Pink
        new Color(150, 50, 255),   // Purple
        new Color(255, 190, 0)     // Orange
    };

    private HoverCard[] cards = new HoverCard[5];

    private final double[] xPositions = {
        0.073, 0.251, 0.427, 0.598, 0.770
    };

    public LevelScreenPanel() {
        setLayout(null);

        try {
            java.net.URL imageURL =
                getClass().getResource("/codebreak/ui/level1.jpg.jpeg");

            if (imageURL != null) {
                background = ImageIO.read(imageURL);
                System.out.println("Background loaded successfully!");
            } else {
                System.out.println("Background image not found!");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        for (int i = 0; i < 5; i++) {
    final int level = i + 1;

    cards[i] = new HoverCard(level, colors[i]);

    // LOCK LEVELS
    cards[i].setEnabled(level <= LevelProgress.unlockedLevel);

    // OPEN LEVEL 1
    cards[i].addActionListener(e -> {
        if (level == 1) {
            new Level1Frame().setVisible(true);

            java.awt.Window window =
                SwingUtilities.getWindowAncestor(this);

            if (window != null) {
                window.dispose();
            }
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Level " + level + " is coming soon!"
            );
        }
    });

    add(cards[i]);
}
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (background != null) {
            g.drawImage(background, 0, 0,
                getWidth(), getHeight(), this);
        }
    }

    @Override
    public void doLayout() {
        int labelWidth = 180;
    int labelHeight = 48;

    for (int i = 0; i < 5; i++) {

        int cardCenterX = (int) (
            getWidth() * (xPositions[i] + 0.079)
        );

        int y = (int) (getHeight() * 0.333) + 43;

        int x = cardCenterX - labelWidth / 2;

        cards[i].setBounds(
            x, y, labelWidth, labelHeight
        );
    }
    }

    private static class HoverCard extends JButton {

        private final Color glowColor;
        private boolean hovering = false;

        public HoverCard(int level, Color color) {
            super("LEVEL " + level);

            glowColor = color;
           
            setFont(new Font("Arial", Font.BOLD, 22));
            setForeground(Color.WHITE);
            setHorizontalAlignment(SwingConstants.CENTER);

            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);

            
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    hovering = true;
                    repaint();
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    hovering = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();

    g2.setRenderingHint(
        RenderingHints.KEY_ANTIALIASING,
        RenderingHints.VALUE_ANTIALIAS_ON
    );

    g2.setFont(getFont());

    FontMetrics fm = g2.getFontMetrics();

    int textX = (getWidth() - fm.stringWidth(getText())) / 2;
    int textY = (getHeight() - fm.getHeight()) / 2
                + fm.getAscent();

    if (hovering) {

        g2.setColor(new Color(
            glowColor.getRed(),
            glowColor.getGreen(),
            glowColor.getBlue(),
            100
        ));

        // Glow around text
        g2.drawString(getText(), textX - 2, textY);
        g2.drawString(getText(), textX + 2, textY);
        g2.drawString(getText(), textX, textY - 2);
        g2.drawString(getText(), textX, textY + 2);

        g2.setColor(glowColor);

    } else {
        g2.setColor(Color.WHITE);
    }

    g2.drawString(getText(), textX, textY);

    g2.dispose();
        }
    }
}
