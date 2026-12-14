
package codebreak.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class Openingpage3 extends JFrame {

    private final Color[] NEON = {
        new Color(0, 225, 255),
        new Color(0, 255, 80),
        new Color(255, 0, 220)
    };

    private Image background;

    private JPanel mainPanel;

    private JButton[] levelButtons = new JButton[3];

    private JLabel[] levelLabels = new JLabel[3];

    // =================================
    // CONSTRUCTOR
    // =================================

    public Openingpage3() {

        setTitle("CODEBREAK - LEVEL 3");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        loadBackground();

        createScreen();

        setVisible(true);
    }

    // =================================
    // LOAD BACKGROUND
    // =================================

    private void loadBackground() {

        URL url = getClass().getResource(
            "/codebreak/ui/level3.jpeg"
        );

        if (url != null) {

            background = new ImageIcon(url).getImage();

        } else {

            JOptionPane.showMessageDialog(
                this,
                "level3.jpeg NOT FOUND!"
            );
        }
    }

    // =================================
    // CREATE SCREEN
    // =================================

    private void createScreen() {

        mainPanel = new JPanel(null) {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                if (background != null) {

                    // FULL SCREEN STRETCH

                    g.drawImage(
                        background,
                        0,
                        0,
                        getWidth(),
                        getHeight(),
                        this
                    );

                } else {

                    g.setColor(Color.BLACK);

                    g.fillRect(
                        0,
                        0,
                        getWidth(),
                        getHeight()
                    );
                }
            }
        };

        mainPanel.setBackground(Color.BLACK);

        String[] names = {
            "LEVEL 1",
            "LEVEL 2",
            "LEVEL 3"
        };

        // =================================
        // CREATE LEVEL CARDS
        // =================================

        for (int i = 0; i < 3; i++) {

            final int level = i;

            // LEVEL LABEL

            levelLabels[i] = new JLabel(
                names[i],
                SwingConstants.CENTER
            );

            levelLabels[i].setForeground(Color.WHITE);

            levelLabels[i].setFont(
                new Font("Arial", Font.BOLD, 20)
            );

            levelLabels[i].setOpaque(false);

            mainPanel.add(levelLabels[i]);

            // INVISIBLE CLICKABLE BUTTON

            levelButtons[i] = new JButton();

            levelButtons[i].setOpaque(false);

            levelButtons[i].setContentAreaFilled(false);

            levelButtons[i].setBorderPainted(false);

            levelButtons[i].setFocusPainted(false);

            levelButtons[i].setFocusable(false);

            levelButtons[i].setCursor(
                new Cursor(Cursor.HAND_CURSOR)
            );

            // NO RECTANGULAR HOVER BORDER

            levelButtons[i].addMouseListener(
                new MouseAdapter() {

                    @Override
                    public void mouseEntered(MouseEvent e) {

                        levelLabels[level].setForeground(
                            NEON[level]
                        );
                    }

                    @Override
                    public void mouseExited(MouseEvent e) {

                        levelLabels[level].setForeground(
                            Color.WHITE
                        );
                    }
                }
            );

            // CLICK ACTION

            // CLICK ACTION

levelButtons[i].addActionListener(e -> {

    Level3VaultFrame vault = new Level3VaultFrame();

    vault.setVisible(true);

    dispose();
});

            mainPanel.add(levelButtons[i]);
        }

        // =================================
        // RESIZE LISTENER
        // =================================

        mainPanel.addComponentListener(
            new ComponentAdapter() {

                @Override
                public void componentResized(ComponentEvent e) {

                    positionLevels();
                }
            }
        );

        add(mainPanel);

        positionLevels();
    }

    // =================================
    // POSITION LEVELS
    // =================================

    private void positionLevels() {

        int w = mainPanel.getWidth();

        int h = mainPanel.getHeight();

        if (w <= 0 || h <= 0) return;

        // CARD POSITIONS

        double[] xPositions = {
            0.165,
            0.405,
            0.645
        };

        int cardWidth = (int)(w * 0.205);

        int cardHeight = (int)(h * 0.445);

        int cardY = (int)(h * 0.335);

        for (int i = 0; i < 3; i++) {

            int x = (int)(w * xPositions[i]);

            // LABEL INSIDE CARD

            levelLabels[i].setBounds(
                x,
                cardY + (int)(cardHeight * 0.08),
                cardWidth,
                35
            );

            // CLICKABLE CARD AREA

            levelButtons[i].setBounds(
                x,
                cardY,
                cardWidth,
                cardHeight
            );
        }
    }

    // =================================
    // MAIN METHOD
    // =================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new Openingpage3();
        });
    }
}
