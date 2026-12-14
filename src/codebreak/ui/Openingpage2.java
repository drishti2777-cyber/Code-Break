
package codebreak.ui;

import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import javax.swing.*;

public class Openingpage2 extends JFrame {

    private Image backgroundImage;
    private JPanel jPanel1;

    private JLabel[] levelLabels = new JLabel[3];
    private JLabel[] starLabels = new JLabel[3];

    private final String[] names = {
        "LEVEL 1", "LEVEL 2", "LEVEL 3"
    };

    private final Color[] colors = {
        new Color(0, 220, 255),
        new Color(0, 255, 150),
        new Color(255, 0, 220)
    };

    private final double[] centers = {
        0.260, 0.500, 0.750
    };

    public Openingpage2() {

      setExtendedState(JFrame.MAXIMIZED_BOTH);
    setLocationRelativeTo(null);
    setResizable(false);

        jPanel1 = new JPanel(null) {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                if (backgroundImage != null) {

                    int panelW = getWidth();
                    int panelH = getHeight();

                    int imgW = backgroundImage.getWidth(this);
                    int imgH = backgroundImage.getHeight(this);

                    if (imgW > 0 && imgH > 0) {

                        double scale = Math.min(
                            (double) panelW / imgW,
                            (double) panelH / imgH
                        );

                        int newW = (int) (imgW * scale);
                        int newH = (int) (imgH * scale);

                        int x = (panelW - newW) / 2;
                        int y = (panelH - newH) / 2;

                       g.drawImage(
    backgroundImage,
    0, 0,
    panelW, panelH,
    this
);
                    }
                }
            }
        };

        setContentPane(jPanel1);

        loadBackground();
        createLevelLabels();
        createStarLabels();

        jPanel1.addComponentListener(new ComponentAdapter() {

            @Override
            public void componentResized(ComponentEvent e) {
                positionComponents();
            }
        });

        setLocationRelativeTo(null);
        setVisible(true);
    }

    // LOAD BACKGROUND IMAGE

    private void loadBackground() {

        URL imageURL = getClass().getResource(
            "/codebreak/ui/level2.jpeg"
        );

        if (imageURL == null) {

            JOptionPane.showMessageDialog(
                this,
                "Image not found! Check level2.jpeg location."
            );

            return;
        }

        backgroundImage = new ImageIcon(imageURL).getImage();

        jPanel1.repaint();
    }

    // CREATE LEVEL LABELS

    private void createLevelLabels() {

        for (int i = 0; i < names.length; i++) {

            final int index = i;

            JLabel levelLabel = new JLabel(
                names[i],
                SwingConstants.CENTER
            );

            levelLabel.setForeground(Color.WHITE);

            levelLabel.setFont(
                new Font("Arial", Font.BOLD, 20)
            );

            levelLabel.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
            );

            levelLabel.addMouseListener(new MouseAdapter() {

                @Override
                public void mouseEntered(MouseEvent e) {
                    levelLabel.setForeground(colors[index]);
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    levelLabel.setForeground(Color.WHITE);
                }

                @Override
                public void mouseClicked(MouseEvent e) {

                    if (index == 0) {

                        // LEVEL 1
                        EscapeRoomFrame1 game =
                            new EscapeRoomFrame1();

                        game.setVisible(true);
                        Openingpage2.this.dispose();

                    } else if (index == 1) {

    if (Level1Progress.level2Unlocked) {

        Level2Frame game = new Level2Frame();
        game.setVisible(true);
        Openingpage2.this.dispose();

    } else {

        JOptionPane.showMessageDialog(
            Openingpage2.this,
            "Complete Level 1 first to unlock Level 2!"
        );
    }
}
                }
            });

            levelLabels[i] = levelLabel;

            jPanel1.add(levelLabel);
        }
    }

    // CREATE STAR LABELS

    private void createStarLabels() {

        for (int i = 0; i < 3; i++) {

            starLabels[i] = new JLabel(
                "★",
                SwingConstants.CENTER
            );

            starLabels[i].setFont(
                new Font("Segoe UI Symbol", Font.BOLD, 30)
            );

            starLabels[i].setForeground(
                new Color(255, 205, 40)
            );

            jPanel1.add(starLabels[i]);
        }
    }

    // POSITION LEVELS AND STARS

    private void positionComponents() {

        int w = jPanel1.getWidth();
        int h = jPanel1.getHeight();

        if (w <= 0 || h <= 0) return;

        int labelW = 130;
        int labelH = 30;

        int labelY = (int) (h * 0.370);

        for (int i = 0; i < 3; i++) {

            int labelX =
                (int) (w * centers[i]) - labelW / 2;

            levelLabels[i].setBounds(
                labelX, labelY, labelW, labelH
            );
        }

        // LEVEL 1 STARS

        int score = Math.max(
            0,
            Math.min(3, Level1Progress.level1Stars)
        );

        int starCenter = (int) (w * centers[0]);
        int starY = (int) (h * 0.68);

        int[] starOffsets = {-44, 0, 44};

        for (int i = 0; i < 3; i++) {

            starLabels[i].setBounds(
                starCenter + starOffsets[i] - 18,
                starY,
                36,
                40
            );

            starLabels[i].setVisible(i < score);
        }

        jPanel1.revalidate();
        jPanel1.repaint();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Level1Progress.loadLatestProgress();

            new Openingpage2();
        });
    }
}
