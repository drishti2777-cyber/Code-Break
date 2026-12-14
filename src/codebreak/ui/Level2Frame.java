
package codebreak.ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class Level2Frame extends JFrame {

    private final Color NEON = new Color(0, 255, 156);
    private final Color DARK = new Color(4, 20, 16);

    private int completed = 0;
    private int currentClue = 0;
    private int xp = 0;

    private boolean[] solved = new boolean[5];

    private JLabel progressLabel;
    private JLabel xpLabel;
    private JProgressBar progressBar;

    private JPanel room;
    private JButton[] hotspots = new JButton[5];
    private JButton backButton;

    private Image background;

    // =================================
    // CONSTRUCTOR
    // =================================

    public Level2Frame() {

        setTitle("CODEBREAK - LEVEL 2");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setUndecorated(true);

        createRoom();

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        getRootPane().registerKeyboardAction(
            e -> dispose(),
            KeyStroke.getKeyStroke("ESCAPE"),
            JComponent.WHEN_IN_FOCUSED_WINDOW
        );

        setVisible(true);

        SwingUtilities.invokeLater(() -> {
            showCurrentHint();
        });
    }

    // =================================
    // CREATE ROOM
    // =================================

    private void createRoom() {

        // LOAD BACKGROUND IMAGE
        URL url = getClass().getResource(
            "/codebreak/ui/level2.png"
        );

        if (url != null) {
            background = new ImageIcon(url).getImage();
        } else {
            JOptionPane.showMessageDialog(
                this,
                "image.png NOT FOUND!\nCheck image location."
            );
        }

        // BACKGROUND PANEL
        room = new JPanel(null) {

            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                if (background != null) {

                    int panelW = getWidth();
                    int panelH = getHeight();

                    int imgW = background.getWidth(this);
                    int imgH = background.getHeight(this);

                    if (imgW > 0 && imgH > 0) {

                        double scale = Math.max(
                            (double) panelW / imgW,
                            (double) panelH / imgH
                        );

                        int newW = (int) (imgW * scale);
                        int newH = (int) (imgH * scale);

                        int x = (panelW - newW) / 2;
                        int y = (panelH - newH) / 2;

                        g.drawImage(
                            background,
                            x, y, newW, newH,
                            this
                        );
                    }

                } else {

                    g.setColor(DARK);
                    g.fillRect(0, 0, getWidth(), getHeight());
                }
            }
        };

        room.setBackground(DARK);

        // PROGRESS LABEL

        progressLabel = new JLabel("MISSION: 0 / 5");
        progressLabel.setForeground(Color.WHITE);
        progressLabel.setFont(
            new Font("Monospaced", Font.BOLD, 15)
        );

        // XP LABEL

        xpLabel = new JLabel("★ XP: 0");
        xpLabel.setForeground(NEON);
        xpLabel.setFont(
            new Font("Monospaced", Font.BOLD, 15)
        );

        // PROGRESS BAR

        progressBar = new JProgressBar(0, 5);
        progressBar.setValue(0);
        progressBar.setStringPainted(true);
        progressBar.setString("0%");
        progressBar.setForeground(NEON);
        progressBar.setBackground(DARK);

        room.add(progressLabel);
        room.add(xpLabel);
        room.add(progressBar);

        // CREATE HOTSPOTS

        for (int i = 0; i < 5; i++) {

            hotspots[i] = new JButton();

            hotspots[i].setOpaque(false);
            hotspots[i].setContentAreaFilled(false);
            hotspots[i].setBorderPainted(false);
            hotspots[i].setFocusPainted(false);

            hotspots[i].setCursor(
                new Cursor(Cursor.HAND_CURSOR)
            );

            room.add(hotspots[i]);
        }

        // HOTSPOT ACTIONS

        hotspots[0].addActionListener(e -> checkObject(0));
        hotspots[1].addActionListener(e -> checkObject(1));
        hotspots[2].addActionListener(e -> checkObject(2));
        hotspots[3].addActionListener(e -> checkObject(3));
        hotspots[4].addActionListener(e -> vaultPuzzle());

        // BACK BUTTON

       backButton = new JButton("NEXT LEVEL >>");

backButton.setBackground(DARK);
backButton.setForeground(NEON);

backButton.setFont(
    new Font("Monospaced", Font.BOLD, 13)
);

backButton.setFocusPainted(false);

backButton.setBorder(
    BorderFactory.createLineBorder(NEON, 2)
);

backButton.setCursor(
    new Cursor(Cursor.HAND_CURSOR)
);

backButton.addActionListener(e -> {

    Openingpage3 nextPage = new Openingpage3();
    nextPage.setVisible(true);

    dispose();
});

room.add(backButton);
        backButton.setBackground(DARK);
        backButton.setForeground(NEON);

        backButton.setFont(
            new Font("Monospaced", Font.BOLD, 13)
        );

        backButton.setFocusPainted(false);

        backButton.setBorder(
            BorderFactory.createLineBorder(NEON, 2)
        );

        backButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        backButton.addActionListener(e -> goBack());

        room.add(backButton);

        room.addComponentListener(
            new ComponentAdapter() {

                @Override
                public void componentResized(ComponentEvent e) {
                    positionElements();
                }
            }
        );

        add(room);
        positionElements();
    }

    // =================================
    // POSITION ELEMENTS
    // =================================

    private void positionElements() {

        int w = room.getWidth();
        int h = room.getHeight();

        if (w <= 0 || h <= 0) return;

        progressLabel.setBounds(
            (int)(w * 0.73), 12, 190, 25
        );

        xpLabel.setBounds(
            (int)(w * 0.90), 12, 110, 25
        );

        progressBar.setBounds(
            (int)(w * 0.73), 40, 190, 12
        );

        setHotspot(0, .19, .36, .30, .24, w, h);
        setHotspot(1, .025, .32, .14, .18, w, h);
        setHotspot(2, .575, .32, .055, .17, w, h);
        setHotspot(3, .87, .12, .125, .60, w, h);
        setHotspot(4, .66, .20, .21, .42, w, h);

        backButton.setBounds(
            (int)(w * .82),
            (int)(h * .92),
            (int)(w * .16),
            35
        );
    }

    // =================================
    // SET HOTSPOT
    // =================================

    private void setHotspot(
        int index,
        double x,
        double y,
        double width,
        double height,
        int w,
        int h
    ) {

        hotspots[index].setBounds(
            (int)(w * x),
            (int)(h * y),
            (int)(w * width),
            (int)(h * height)
        );
    }

    // =================================
    // SHOW HINT
    // =================================

    private void showCurrentHint() {

        String hint = "";

        switch (currentClue) {

            case 0:
                hint = "I have a screen but no eyes.\n"
                     + "I show you things but cannot speak.\n"
                     + "Find me in the laboratory!";
                break;

            case 1:
                hint = "I look like a giant ball.\n"
                     + "I show countries and oceans.\n"
                     + "Find me!";
                break;

            case 2:
                hint = "I have numbers and buttons.\n"
                     + "You press me to enter a secret code.\n"
                     + "Find me!";
                break;

            case 3:
                hint = "I store lots of information.\n"
                     + "I work quietly day and night.\n"
                     + "Find me!";
                break;
        }

        if (currentClue < 4) {

            JOptionPane.showMessageDialog(
                this,
                "YOUR NEXT CLUE:\n\n" + hint,
                "MISSION CLUE",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // =================================
    // CHECK OBJECT
    // =================================

    private void checkObject(int objectIndex) {

        if (objectIndex != currentClue) {

            JOptionPane.showMessageDialog(
                this,
                "Oops! 😂\n\n"
                + "This is not the correct object.\n"
                + "Follow your current clue!"
            );

            return;
        }

        if (solved[objectIndex]) return;

        askPuzzle(objectIndex);
    }

    // =================================
    // OBJECT PUZZLES
    // =================================

    private void askPuzzle(int index) {

        String question = "";
        String answer = "";

        switch (index) {

            case 0:
                question = "MONITOR PUZZLE\n\n"
                         + "01001000 01001001\n\n"
                         + "Decode the hidden message:";
                answer = "HI";
                break;

            case 1:
                question = "GLOBE PUZZLE\n\n"
                         + "Find the missing number:\n\n"
                         + "2, 6, 18, 54, ?";
                answer = "162";
                break;

            case 2:
                question = "KEYPAD PUZZLE\n\n"
                         + "Decode the encrypted word:\n\n"
                         + "FDW\n\n"
                         + "Hint: Shift 3 letters backward.";
                answer = "CAT";
                break;

            case 3:
                question = "SERVER PUZZLE\n\n"
                         + "Predict the output:\n\n"
                         + "a = 7\n"
                         + "b = 4\n"
                         + "print(a + b * 2)";
                answer = "15";
                break;
        }

        String userAnswer = JOptionPane.showInputDialog(
            this,
            question
        );

        if (userAnswer == null) return;

        if (userAnswer.trim().equalsIgnoreCase(answer)) {

            completePuzzle(index);

        } else {

            JOptionPane.showMessageDialog(
                this,
                "WRONG ANSWER! ❌\n\n"
                + "Try again. You must solve this puzzle first!"
            );
        }
    }

    // =================================
    // COMPLETE PUZZLE
    // =================================


private void completePuzzle(int index) {

    if (solved[index]) return;

    solved[index] = true;

    completed++;
    xp += 25;

    hotspots[index].setEnabled(false);

    updateHUD();

    JOptionPane.showMessageDialog(
        this,
        "ACCESS GRANTED! 🎉\n\n"
        + "Puzzle solved successfully!\n"
        + "Object discovered!\n"
        + "+25 XP"
    );

    if (completed < 4) {

        currentClue++;

        showCurrentHint();

    } else {

        currentClue = 4;

        JOptionPane.showMessageDialog(
            this,
            "AMAZING! 🎉\n\n"
            + "All four puzzles solved!\n"
            + "FINAL VAULT UNLOCKED!"
        );
    }
}

// =================================
// FINAL VAULT
// =================================

private void vaultPuzzle() {

    if (completed < 4) {

        JOptionPane.showMessageDialog(
            this,
            "VAULT LOCKED! 🔒\n\n"
            + "Solve all four puzzles first."
        );

        return;
    }

    if (solved[4]) return;

    String answer = JOptionPane.showInputDialog(
        this,
        "FINAL NETWORK VAULT\n\n"
        + "Enter the master password:\n\n"
        + "Hint: N + E + T + WORK"
    );

    if (answer == null) {
        return;
    }

    if (answer.trim().equalsIgnoreCase("NETWORK")) {

        solved[4] = true;

        completed = 5;
        xp += 25;

        hotspots[4].setEnabled(false);

        int stars;

        if (xp >= 125) {
            stars = 3;
        } else if (xp >= 75) {
            stars = 2;
        } else if (xp >= 25) {
            stars = 1;
        } else {
            stars = 0;
        }

        Level2ProgressFrame.saveStars(stars);

        updateHUD();

        backButton.setEnabled(true);

        JOptionPane.showMessageDialog(
            this,
            "LEVEL 2 COMPLETED! 🎉\n\n"
            + "MISSION: " + completed + "/5\n"
            + "XP: " + xp + "\n"
            + "Stars Earned: " + stars + "/3\n\n"
            + "Click NEXT LEVEL to continue!"
        );

    } else {

        JOptionPane.showMessageDialog(
            this,
            "Wrong password! Try again."
        );
    }
}



    // =================================
    // UPDATE HUD
    // =================================

    private void updateHUD() {

        progressLabel.setText(
            "MISSION: " + completed + " / 5"
        );

        xpLabel.setText(
            "★ XP: " + xp
        );

        progressBar.setValue(completed);

        progressBar.setString(
            (completed * 20) + "%"
        );

        room.repaint();
    }

    // =================================
    // BACK TO MENU
    // =================================

    private void goBack() {

        int choice = JOptionPane.showConfirmDialog(
            this,
            "congrats u completed the mission",
            "Next level",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    // =================================
    // MAIN METHOD
    // =================================

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Level2Frame();
        });
    }
}
