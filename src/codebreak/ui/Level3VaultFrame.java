package codebreak.ui;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import java.awt.image.BufferedImage;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.*;
import javax.swing.border.EmptyBorder;

public class Level3VaultFrame extends JFrame {

    private static final Color BG_DARK = new Color(8, 10, 24);
    private static final Color PANEL_BG = new Color(14, 18, 42, 225);
    private static final Color NEON_CYAN = new Color(0, 229, 255);
    private static final Color NEON_PURPLE = new Color(168, 85, 247);
    private static final Color TEXT_MUTED = new Color(175, 188, 220);

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel rootPanel = new JPanel(cardLayout);

    private int xp = 0;

    private final Map<String, Boolean> solvedMap =
            new LinkedHashMap<>();

    private final Map<String, ChallengeCardPanel> cardWidgets =
            new LinkedHashMap<>();

    private JLabel xpLabel;
    private JLabel progressCountLabel;
    private JProgressBar systemProgressBar;

    public Level3VaultFrame() {
        setTitle("CODEBREAK - Level 3: The Encrypted Vault");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Window full screen mein open hogi
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Minimize, maximize aur close buttons visible rahenge
        setUndecorated(false);
        setResizable(true);
        setLocationRelativeTo(null);

        initChallengeState();

        rootPanel.add(
                new Scene1PortalPanel(
                        () -> cardLayout.show(rootPanel, "NEXUS")
                ),
                "PORTAL"
        );

        rootPanel.add(createNexusScreen(), "NEXUS");
        rootPanel.add(createEvidenceHubScreen(), "EVIDENCE");

        setContentPane(rootPanel);
        cardLayout.show(rootPanel, "PORTAL");
    }

    private void initChallengeState() {
        for (int i = 1; i <= 5; i++) {
            solvedMap.put(String.format("%02d", i), false);
        }
    }

    // SCREEN 2 - NEXUS AI

    private JPanel createNexusScreen() {
        BackgroundPanel bg = new BackgroundPanel(
                "/codebreak/ui/evidence_hub_bg.png"
        );
        bg.setLayout(new GridBagLayout());

        NeonPanel modal = new NeonPanel(
                NEON_CYAN, PANEL_BG, 50
        );
        modal.setLayout(new BorderLayout(24, 14));
        modal.setBorder(new EmptyBorder(16, 22, 24, 24));
        modal.setPreferredSize(new Dimension(1050, 450));

        // HEADER
        JLabel header = new JLabel("NEXUS");
        header.setFont(new Font("Monospaced", Font.BOLD, 16));
        header.setForeground(NEON_CYAN);
        modal.add(header, BorderLayout.NORTH);

        // NEXA AI IMAGE (aspect ratio preserved taaki side se cut na ho)
        int boxW = 320;
        int boxH = 320;

        JLabel avatarLabel = new JLabel("", SwingConstants.CENTER);
        avatarLabel.setPreferredSize(new Dimension(boxW, boxH));
        avatarLabel.setMaximumSize(new Dimension(boxW, boxH));
        avatarLabel.setBorder(
                BorderFactory.createLineBorder(NEON_PURPLE, 2)
        );
        avatarLabel.setOpaque(false);

        URL nexaURL = getClass().getResource(
                "/codebreak/ui/nexa_ai.png"
        );

        if (nexaURL != null) {
            ImageIcon originalIcon = new ImageIcon(nexaURL);
            int origW = originalIcon.getIconWidth();
            int origH = originalIcon.getIconHeight();

            if (origW > 0 && origH > 0) {
                double scale = Math.min(
                        (double) (boxW - 8) / origW,
                        (double) (boxH - 8) / origH
                );
                int scaledW = Math.max(1, (int) Math.round(origW * scale));
                int scaledH = Math.max(1, (int) Math.round(origH * scale));

                Image scaledImg = originalIcon.getImage().getScaledInstance(
                        scaledW,
                        scaledH,
                        Image.SCALE_SMOOTH
                );
                avatarLabel.setIcon(new ImageIcon(scaledImg));
            }
        } else {
            System.out.println("nexa_ai.png image not found!");
            avatarLabel.setText("NEXA AI");
            avatarLabel.setForeground(NEON_CYAN);
        }

        modal.add(avatarLabel, BorderLayout.WEST);

        // DIALOGUE
        JTextArea dialogue = new JTextArea(
                "\"SO... YOU ACTUALLY FOUND THE BACKDOOR.\"\n\n"
                + "5 LOCKED FILES.\n"
                + "0 SUCCESSFUL BREACHES.\n\n"
                + "One wrong move trips the alarm.\n"
                + "Every right call pulls you closer to the truth.\n"
                + "The clock is ticking. The terminal is live.\n"
                + "ARE YOU READY TO BREAK ZERO?"
        );

        dialogue.setFont(new Font("Monospaced", Font.BOLD, 16));
        dialogue.setForeground(Color.WHITE);
        dialogue.setBackground(new Color(14, 18, 42));
        dialogue.setCaretColor(Color.CYAN);
        dialogue.setLineWrap(true);
        dialogue.setWrapStyleWord(true);
        dialogue.setEditable(false);
        dialogue.setFocusable(false);
        dialogue.setOpaque(true);
        dialogue.setBorder(new EmptyBorder(15, 15, 15, 15));

        modal.add(dialogue, BorderLayout.CENTER);

        // BUTTONS
        JPanel bottomBar = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 16, 0)
        );
        bottomBar.setOpaque(false);

        JButton backBtn = createNeonButton("<< BACK", NEON_CYAN);
        backBtn.addActionListener(e -> cardLayout.show(rootPanel, "PORTAL"));

        JButton acceptBtn = createNeonButton("ACCEPT MISSION >>", NEON_PURPLE);
        acceptBtn.addActionListener(e -> cardLayout.show(rootPanel, "EVIDENCE"));

        bottomBar.add(backBtn);
        bottomBar.add(acceptBtn);

        modal.add(bottomBar, BorderLayout.SOUTH);

        bg.add(modal);
        return bg;
    }

    // SCREEN 3 - EVIDENCE FILES

    private JPanel createEvidenceHubScreen() {
        BackgroundPanel bg =
                new BackgroundPanel("/codebreak/ui/evidence_hub_bg.png");

        bg.setLayout(new BorderLayout(16, 16));
        bg.setBorder(new EmptyBorder(24, 36, 24, 36));

        NeonPanel titleBanner =
                new NeonPanel(NEON_CYAN, PANEL_BG, 14);
        titleBanner.setLayout(new BorderLayout());
        titleBanner.setBorder(new EmptyBorder(12, 20, 12, 20));

        JLabel title = new JLabel(
                "PROJECT ZERO - EVIDENCE FILES",
                SwingConstants.CENTER
        );
        title.setFont(new Font("Monospaced", Font.BOLD, 22));
        title.setForeground(Color.WHITE);

        titleBanner.add(title, BorderLayout.CENTER);
        bg.add(titleBanner, BorderLayout.NORTH);

        JPanel cardsGrid =
                new JPanel(new GridLayout(1, 5, 14, 0));
        cardsGrid.setOpaque(false);

        addChallengeCard(
                cardsGrid, "01",
                "CODE\nDEBUGGER",
                "Find the code\nerror", "</>"
        );

        addChallengeCard(
                cardsGrid, "02",
                "SQL\nINVESTIGATION",
                "Find hidden\nrecords", "DB"
        );

        addChallengeCard(
                cardsGrid, "03",
                "CIPHER\nLAB",
                "Decode secret\nmessages", "KEY"
        );

        addChallengeCard(
                cardsGrid, "04",
                "MYSTERY\nCASE FILE",
                "Identify the\nculprit", "CASE"
        );

        addChallengeCard(
                cardsGrid, "05",
                "ALGORITHM\nCORE",
                "Solve the final\nchallenge", "CORE"
        );

        bg.add(cardsGrid, BorderLayout.CENTER);

        JPanel footer =
                new JPanel(new BorderLayout(16, 0));
        footer.setOpaque(false);

        xpLabel = new JLabel("★ XP: " + xp);
        xpLabel.setFont(new Font("Monospaced", Font.BOLD, 16));
        xpLabel.setForeground(new Color(250, 204, 21));
        footer.add(xpLabel, BorderLayout.WEST);

        JPanel progressBox =
                new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 0));
        progressBox.setOpaque(false);

        JLabel progTitle = new JLabel("SYSTEM PROGRESS:");
        progTitle.setFont(new Font("Monospaced", Font.BOLD, 13));
        progTitle.setForeground(Color.WHITE);

        systemProgressBar = new JProgressBar(0, 5);
        systemProgressBar.setValue(0);
        systemProgressBar.setPreferredSize(new Dimension(220, 22));
        systemProgressBar.setForeground(NEON_CYAN);
        systemProgressBar.setBackground(new Color(20, 26, 56));
        systemProgressBar.setBorder(
                BorderFactory.createLineBorder(NEON_CYAN, 1)
        );

        progressCountLabel = new JLabel("0/5");
        progressCountLabel.setFont(
                new Font("Monospaced", Font.BOLD, 15)
        );
        progressCountLabel.setForeground(Color.WHITE);

        progressBox.add(progTitle);
        progressBox.add(systemProgressBar);
        progressBox.add(progressCountLabel);

        footer.add(progressBox, BorderLayout.CENTER);

        JButton backBtn = createNeonButton("<- BACK", NEON_CYAN);
        backBtn.addActionListener(e -> cardLayout.show(rootPanel, "NEXUS"));
        footer.add(backBtn, BorderLayout.EAST);

        bg.add(footer, BorderLayout.SOUTH);
        return bg;
    }

    // CHALLENGE CARDS

    private void addChallengeCard(
            JPanel parent,
            String num,
            String title,
            String desc,
            String tag
    ) {
        ChallengeCardPanel card =
                new ChallengeCardPanel(num, title, desc, tag);

        card.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                openChallenge(
                        num,
                        title.replace("\n", " ")
                );
            }
        });

        cardWidgets.put(num, card);
        parent.add(card);
    }

    // OPEN PUZZLES

    private void openChallenge(
            String id,
            String challengeName
    ) {
        if (Boolean.TRUE.equals(solvedMap.get(id))) {
            JOptionPane.showMessageDialog(
                    this,
                    "File " + id + " is already decrypted!"
            );
            return;
        }

        String question;
        String answer;

        switch (id) {
            case "01":
                question =
                        "JAVA DEBUGGER:\n\n"
                        + "In for(int i = 0; i <= arr.length; i++),\n"
                        + "which exception occurs on the last step?";
                answer = "ArrayIndexOutOfBoundsException";
                break;

            case "02":
                question =
                        "SQL INVESTIGATION:\n\n"
                        + "Which SQL clause filters rows AFTER GROUP BY?";
                answer = "HAVING";
                break;

            case "03":
                question =
                        "CIPHER LAB:\n\n"
                        + "Caesar cipher (-3 shift):\n"
                        + "KHOOR decodes to?";
                answer = "HELLO";
                break;

            case "04":
                question =
                        "MYSTERY CASE FILE:\n\n"
                        + "The access log contains terminal ID TERM-09.\n"
                        + "Enter the terminal ID:";
                answer = "TERM-09";
                break;

            case "05":
                question =
                        "ALGORITHM CORE:\n\n"
                        + "What is the worst-case time complexity\n"
                        + "of Binary Search?";
                answer = "O(log n)";
                break;

            default:
                return;
        }

        ChallengeQuestionDialog dialog =
                new ChallengeQuestionDialog(
                        this,
                        id,
                        challengeName,
                        question,
                        answer
                );

        dialog.setVisible(true);

        if (dialog.isSolved()) {
            solvedMap.put(id, true);
            xp += 100;

            ChallengeCardPanel card = cardWidgets.get(id);
            if (card != null) {
                card.setSolved(true);
            }

            refreshProgressUI();
        }
    }

    // UPDATE PROGRESS

    private void refreshProgressUI() {
        int solvedCount = 0;

        for (boolean done : solvedMap.values()) {
            if (done) {
                solvedCount++;
            }
        }

        xpLabel.setText("★ XP: " + xp);
        systemProgressBar.setValue(solvedCount);
        progressCountLabel.setText(solvedCount + "/5");

        if (solvedCount == 5) {
            JOptionPane.showMessageDialog(
                    this,
                    "PROJECT ZERO DECRYPTED!\n\n"
                    + "ALL FIVE FILES RECOVERED!\n\n"
                    + "TOTAL XP: " + xp,
                    "LEVEL 3 COMPLETED",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    // NEON BUTTON

    private JButton createNeonButton(
            String text,
            Color accent
    ) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Monospaced", Font.BOLD, 14));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(22, 18, 48));
        btn.setFocusPainted(false);
        btn.setCursor(
                Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
        );
        btn.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(accent, 2),
                        new EmptyBorder(10, 22, 10, 22)
                )
        );
        return btn;
    }

    // LOAD IMAGE ICON

    private void loadIconIntoLabel(
            JLabel label,
            String resourcePath,
            int w,
            int h
    ) {
        URL url = getClass().getResource(resourcePath);
        if (url != null) {
            Image original = new ImageIcon(url).getImage();
            int origW = original.getWidth(null);
            int origH = original.getHeight(null);

            if (origW <= 0 || origH <= 0) {
                return;
            }

            BufferedImage zoomedImage = new BufferedImage(
                    w, h,
                    BufferedImage.TYPE_INT_ARGB
            );

            Graphics2D g2 = zoomedImage.createGraphics();
            g2.setRenderingHint(
                    RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BICUBIC
            );

            double zoom = 1.0;
            int drawWidth = (int) Math.round(w * zoom);
            int drawHeight = (int) Math.round(h * zoom);

            int x = (w - drawWidth) / 2;
            int y = (h - drawHeight) / 2;

            g2.drawImage(original, x, y, drawWidth, drawHeight, null);
            g2.dispose();

            label.setText("");
            label.setIcon(new ImageIcon(zoomedImage));
            label.setHorizontalAlignment(SwingConstants.CENTER);
            label.setVerticalAlignment(SwingConstants.CENTER);
        }
    }

    // BACKGROUND PANEL

    private static class BackgroundPanel extends JPanel {
        private final Image bgImage;

        BackgroundPanel(String resourcePath) {
            URL url = getClass().getResource(resourcePath);
            bgImage = (url != null)
                    ? new ImageIcon(url).getImage()
                    : null;
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            if (bgImage != null) {
                g2.setRenderingHint(
                        RenderingHints.KEY_INTERPOLATION,
                        RenderingHints.VALUE_INTERPOLATION_BILINEAR
                );

                int panelW = getWidth();
                int panelH = getHeight();
                int imgW = bgImage.getWidth(this);
                int imgH = bgImage.getHeight(this);

                if (imgW > 0 && imgH > 0) {
                    double scale = Math.max(
                            (double) panelW / imgW,
                            (double) panelH / imgH
                    );
                    int drawW = (int) Math.round(imgW * scale);
                    int drawH = (int) Math.round(imgH * scale);
                    int x = (panelW - drawW) / 2;
                    int y = (panelH - drawH) / 2;

                    g2.drawImage(bgImage, x, y, drawW, drawH, this);
                }
            } else {
                GradientPaint gp = new GradientPaint(
                        0, 0,
                        BG_DARK,
                        getWidth(),
                        getHeight(),
                        new Color(36, 14, 68)
                );
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());
            }

            g2.dispose();
        }
    }

    // NEON PANEL

    private static class NeonPanel extends JPanel {
        private final Color borderColor;
        private final Color fillColor;
        private final int arc;

        NeonPanel(
                Color borderColor,
                Color fillColor,
                int arc
        ) {
            this.borderColor = borderColor;
            this.fillColor = fillColor;
            this.arc = arc;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
            );

            Shape shape = new RoundRectangle2D.Float(
                    1,
                    1,
                    getWidth() - 2,
                    getHeight() - 2,
                    arc,
                    arc
            );

            g2.setColor(fillColor);
            g2.fill(shape);

            g2.setColor(borderColor);
            g2.setStroke(new BasicStroke(2f));
            g2.draw(shape);

            g2.dispose();
            super.paintComponent(g);
        }
    }

    // CHALLENGE CARD PANEL

    private static class ChallengeCardPanel extends NeonPanel {
        private final JLabel statusBadge;

        ChallengeCardPanel(
                String number,
                String title,
                String description,
                String iconTag
        ) {
            super(NEON_CYAN, PANEL_BG, 16);

            setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
            setBorder(new EmptyBorder(14, 12, 14, 12));
            setCursor(
                    Cursor.getPredefinedCursor(Cursor.HAND_CURSOR)
            );

            JLabel numLabel = new JLabel(number);
            numLabel.setFont(new Font("Monospaced", Font.BOLD, 13));
            numLabel.setForeground(Color.WHITE);
            numLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel iconBox = new JLabel(iconTag, SwingConstants.CENTER);
            iconBox.setFont(new Font("Monospaced", Font.BOLD, 20));
            iconBox.setForeground(NEON_CYAN);
            iconBox.setPreferredSize(new Dimension(72, 72));
            iconBox.setMaximumSize(new Dimension(72, 72));
            iconBox.setBorder(
                    BorderFactory.createLineBorder(NEON_PURPLE, 2)
            );
            iconBox.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel titleLabel = new JLabel(
                    "<html><center>"
                    + title.replace("\n", "<br>")
                    + "</center></html>"
            );
            titleLabel.setFont(new Font("SansSerif", Font.BOLD, 14));
            titleLabel.setForeground(Color.WHITE);
            titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel descLabel = new JLabel(
                    "<html><center>"
                    + description.replace("\n", "<br>")
                    + "</center></html>"
            );
            descLabel.setFont(new Font("SansSerif", Font.PLAIN, 12));
            descLabel.setForeground(TEXT_MUTED);
            descLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

            statusBadge = new JLabel("LOCKED / READY");
            statusBadge.setFont(new Font("Monospaced", Font.BOLD, 11));
            statusBadge.setForeground(NEON_CYAN);
            statusBadge.setAlignmentX(Component.CENTER_ALIGNMENT);

            add(numLabel);
            add(Box.createVerticalStrut(14));
            add(iconBox);
            add(Box.createVerticalStrut(16));
            add(titleLabel);
            add(Box.createVerticalStrut(8));
            add(descLabel);
            add(Box.createVerticalGlue());
            add(statusBadge);
        }

        void setSolved(boolean solved) {
            if (solved) {
                statusBadge.setText("DECRYPTED ✓");
                statusBadge.setForeground(new Color(74, 222, 128));
            }
            repaint();
        }
    }

    // MAIN METHOD

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new Level3VaultFrame().setVisible(true)
        );
    }
}