package codebreak.ui;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.RenderingHints;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;
import javax.swing.border.EmptyBorder;

/**
 * First-screen redesign for CODEBREAK.
 *
 * This is a hand-built Swing screen, separate from the NetBeans-generated
 * WelcomeFrame so the original screen remains available as a fallback.
 */
public class WelcomeFrameV2 extends JFrame {

    private static final Color CYAN = new Color(0, 225, 255);
    private static final Color TEXT = new Color(239, 246, 255);
    private static final Color MUTED = new Color(155, 177, 204);

    private final AnimatedBackdrop backdrop = new AnimatedBackdrop();

    public WelcomeFrameV2() {
        super("CODEBREAK | Cyber Escape Protocol");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 650));
        setSize(1280, 800);
        setLocationRelativeTo(null);

        backdrop.setLayout(new BorderLayout());
        backdrop.add(buildHeader(), BorderLayout.NORTH);
        backdrop.add(buildHeroContent(), BorderLayout.CENTER);
        backdrop.add(buildFooter(), BorderLayout.SOUTH);

        setContentPane(backdrop);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosed(WindowEvent e) {
                backdrop.stopAnimation();
            }
        });
    }

    private JPanel buildHeader() {
        JPanel header = transparentPanel(new BorderLayout());
        header.setBorder(new EmptyBorder(24, 54, 16, 54));

        JPanel brand = transparentPanel(new FlowLayout(FlowLayout.LEFT, 13, 0));

        JLabel monogram = new JLabel("CB", SwingConstants.CENTER);
        monogram.setFont(new Font("Segoe UI", Font.BOLD, 16));
        monogram.setForeground(CYAN);
        monogram.setPreferredSize(new Dimension(42, 38));
        monogram.setBorder(BorderFactory.createLineBorder(
                new Color(0, 225, 255, 150), 1));

        JPanel brandText = transparentPanel();
        brandText.setLayout(new BoxLayout(brandText, BoxLayout.Y_AXIS));

        JLabel brandName = label("CODEBREAK", 15, Font.BOLD, TEXT);
        JLabel brandSub = label("CYBER ESCAPE PROTOCOL", 9, Font.PLAIN, MUTED);
        brandText.add(brandName);
        brandText.add(Box.createVerticalStrut(3));
        brandText.add(brandSub);

        brand.add(monogram);
        brand.add(brandText);

        JPanel systemStatus = transparentPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        JLabel statusDot = label("●", 12, Font.BOLD, new Color(70, 245, 170));
        JLabel statusText = label("SYSTEM READY", 11, Font.BOLD, new Color(190, 220, 235));
        systemStatus.add(statusDot);
        systemStatus.add(statusText);
        systemStatus.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(70, 245, 170, 75), 1),
                new EmptyBorder(2, 12, 2, 12)));

        header.add(brand, BorderLayout.WEST);
        header.add(systemStatus, BorderLayout.EAST);
        return header;
    }

    private JPanel buildHeroContent() {
        JPanel content = transparentPanel(new GridBagLayout());

        GridBagConstraints left = new GridBagConstraints();
        left.gridx = 0;
        left.gridy = 0;
        left.weightx = 0.64;
        left.weighty = 1.0;
        left.fill = GridBagConstraints.BOTH;
        left.anchor = GridBagConstraints.CENTER;
        left.insets = new Insets(25, 7, 35, 28);

        GridBagConstraints right = new GridBagConstraints();
        right.gridx = 1;
        right.gridy = 0;
        right.weightx = 0.36;
        right.weighty = 1.0;
        right.fill = GridBagConstraints.BOTH;
        right.anchor = GridBagConstraints.CENTER;
        right.insets = new Insets(25, 12, 35, 54);

        content.add(buildHeroCopy(), left);
        content.add(buildMissionCard(), right);
        return content;
    }

    private JPanel buildHeroCopy() {
        JPanel hero = transparentPanel();
        hero.setLayout(new BoxLayout(hero, BoxLayout.Y_AXIS));
        hero.setBorder(new EmptyBorder(35, 54, 30, 10));

        JLabel eyebrow = label("✦  INTERACTIVE CYBERSECURITY ADVENTURE",
                12, Font.BOLD, CYAN);
        eyebrow.setAlignmentX(LEFT_ALIGNMENT);

        JPanel titleLine = transparentPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JLabel code = label("CODE", 68, Font.BOLD, TEXT);
        JLabel breakWord = label("BREAK", 68, Font.BOLD, CYAN);
        titleLine.add(code);
        titleLine.add(breakWord);
        titleLine.setAlignmentX(LEFT_ALIGNMENT);

        JLabel tagline = label("THINK. DECODE. ESCAPE.", 20, Font.BOLD,
                new Color(190, 205, 230));
        tagline.setAlignmentX(LEFT_ALIGNMENT);

        JPanel accentLine = transparentPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JPanel line = new JPanel();
        line.setBackground(CYAN);
        line.setPreferredSize(new Dimension(82, 3));
        line.setMaximumSize(new Dimension(82, 3));
        accentLine.add(line);
        accentLine.setAlignmentX(LEFT_ALIGNMENT);

        JLabel description = new JLabel(
                "<html><div style='width:470px;'>"
                + "Step into a digital mystery where every clue matters. "
                + "Explore hidden objects, solve logic challenges, and "
                + "unlock your way through the unknown."
                + "</div></html>");
        description.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        description.setForeground(MUTED);
        description.setAlignmentX(LEFT_ALIGNMENT);

        NeonButton startButton = new NeonButton("INITIALIZE EXPERIENCE  →");
        startButton.setFont(new Font("Segoe UI", Font.BOLD, 15));
        startButton.setPreferredSize(new Dimension(305, 58));
        startButton.setMinimumSize(new Dimension(305, 58));
        startButton.setMaximumSize(new Dimension(305, 58));
        startButton.setAlignmentX(LEFT_ALIGNMENT);
        startButton.setToolTipText("Continue to player login");
        startButton.addActionListener(e -> openLogin());

        JButton howItWorks = new JButton("HOW IT WORKS  ↗");
        howItWorks.setFont(new Font("Segoe UI", Font.BOLD, 12));
        howItWorks.setForeground(new Color(170, 205, 225));
        howItWorks.setContentAreaFilled(false);
        howItWorks.setBorder(BorderFactory.createEmptyBorder(8, 4, 8, 4));
        howItWorks.setFocusPainted(false);
        howItWorks.setCursor(java.awt.Cursor.getPredefinedCursor(
                java.awt.Cursor.HAND_CURSOR));
        howItWorks.setAlignmentX(LEFT_ALIGNMENT);
        howItWorks.addActionListener(e -> showHowItWorks());

        JPanel facts = transparentPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        facts.setAlignmentX(LEFT_ALIGNMENT);
        facts.add(label("JAVA POWERED", 10, Font.BOLD, new Color(130, 160, 190)));
        facts.add(Box.createHorizontalStrut(22));
        facts.add(label("PUZZLE-DRIVEN", 10, Font.BOLD, new Color(130, 160, 190)));
        facts.add(Box.createHorizontalStrut(22));
        facts.add(label("PLAYER PROGRESS", 10, Font.BOLD, new Color(130, 160, 190)));

        hero.add(eyebrow);
        hero.add(Box.createVerticalStrut(24));
        hero.add(titleLine);
        hero.add(Box.createVerticalStrut(9));
        hero.add(tagline);
        hero.add(Box.createVerticalStrut(22));
        hero.add(accentLine);
        hero.add(Box.createVerticalStrut(22));
        hero.add(description);
        hero.add(Box.createVerticalStrut(34));
        hero.add(startButton);
        hero.add(Box.createVerticalStrut(10));
        hero.add(howItWorks);
        hero.add(Box.createVerticalStrut(34));
        hero.add(facts);

        return hero;
    }

    private JPanel buildMissionCard() {
        RoundedCard card = new RoundedCard();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(28, 27, 26, 27));

        JLabel overline = label("YOUR NEXT ADVENTURE", 10, Font.BOLD, CYAN);
        overline.setAlignmentX(LEFT_ALIGNMENT);

        JLabel heading = label("THE SYSTEM IS LOCKED.", 21, Font.BOLD, TEXT);
        heading.setAlignmentX(LEFT_ALIGNMENT);

        JLabel body = new JLabel(
                "<html><div style='width:275px;'>"
                + "Your mission is to investigate, think critically, "
                + "and recover the hidden access sequence."
                + "</div></html>");
        body.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        body.setForeground(MUTED);
        body.setAlignmentX(LEFT_ALIGNMENT);

        JPanel separator = transparentPanel();
        separator.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
        separator.setPreferredSize(new Dimension(300, 1));
        separator.setBackground(new Color(0, 225, 255, 75));
        separator.setOpaque(true);

        card.add(overline);
        card.add(Box.createVerticalStrut(13));
        card.add(heading);
        card.add(Box.createVerticalStrut(12));
        card.add(body);
        card.add(Box.createVerticalStrut(23));
        card.add(separator);
        card.add(Box.createVerticalStrut(22));
        card.add(stepRow("01", "OBSERVE", "Search the environment for clues."));
        card.add(Box.createVerticalStrut(17));
        card.add(stepRow("02", "DECODE", "Solve puzzles and connect evidence."));
        card.add(Box.createVerticalStrut(17));
        card.add(stepRow("03", "ESCAPE", "Unlock the next stage of the mission."));
        card.add(Box.createVerticalStrut(24));

        JLabel note = label("ACCESS • LOGIC • DISCOVERY", 10, Font.BOLD,
                new Color(130, 165, 190));
        note.setAlignmentX(LEFT_ALIGNMENT);
        card.add(note);

        return card;
    }

    private JPanel stepRow(String number, String title, String detail) {
        JPanel row = transparentPanel(new BorderLayout(13, 0));

        JLabel numberLabel = label(number, 15, Font.BOLD, CYAN);
        numberLabel.setPreferredSize(new Dimension(28, 25));
        numberLabel.setVerticalAlignment(SwingConstants.TOP);

        JPanel text = transparentPanel();
        text.setLayout(new BoxLayout(text, BoxLayout.Y_AXIS));

        JLabel titleLabel = label(title, 12, Font.BOLD, TEXT);
        JLabel detailLabel = label(detail, 11, Font.PLAIN, MUTED);

        text.add(titleLabel);
        text.add(Box.createVerticalStrut(4));
        text.add(detailLabel);

        row.add(numberLabel, BorderLayout.WEST);
        row.add(text, BorderLayout.CENTER);
        return row;
    }

    private JPanel buildFooter() {
        JPanel footer = transparentPanel(new BorderLayout());
        footer.setBorder(new EmptyBorder(10, 54, 20, 54));

        JLabel left = label("© CODEBREAK  •  THINK BEFORE YOU CLICK",
                9, Font.BOLD, new Color(105, 135, 165));
        JLabel right = label("DESKTOP EDITION  /  BUILD 02",
                9, Font.BOLD, new Color(105, 135, 165));

        footer.add(left, BorderLayout.WEST);
        footer.add(right, BorderLayout.EAST);
        return footer;
    }

    private void openLogin() {
        LoginFrame login = new LoginFrame();
        login.setLocationRelativeTo(this);
        login.setVisible(true);
        dispose();
    }

    private void showHowItWorks() {
        JOptionPane.showMessageDialog(
                this,
                "OBSERVE  — Explore the scene and discover clues.\n"
                + "DECODE   — Solve Java, DBMS and logic challenges.\n"
                + "ESCAPE   — Complete missions and unlock new stages.",
                "HOW CODEBREAK WORKS",
                JOptionPane.INFORMATION_MESSAGE);
    }

    private static JLabel label(String text, int size, int style, Color color) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", style, size));
        label.setForeground(color);
        return label;
    }

    private static JPanel transparentPanel() {
        JPanel panel = new JPanel();
        panel.setOpaque(false);
        return panel;
    }

    private static JPanel transparentPanel(java.awt.LayoutManager layout) {
        JPanel panel = new JPanel(layout);
        panel.setOpaque(false);
        return panel;
    }

    private static final class RoundedCard extends JPanel {
        RoundedCard() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            g2.setColor(new Color(7, 24, 43, 218));
            g2.fillRoundRect(0, 0, w - 1, h - 1, 24, 24);

            g2.setStroke(new BasicStroke(1.2f));
            g2.setColor(new Color(0, 210, 245, 95));
            g2.drawRoundRect(0, 0, w - 1, h - 1, 24, 24);

            g2.setColor(new Color(0, 210, 245, 28));
            g2.drawRoundRect(7, 7, w - 15, h - 15, 18, 18);

            g2.dispose();
            super.paintComponent(graphics);
        }
    }

    private static final class AnimatedBackdrop extends JPanel {
        private final ArrayList<Particle> particles = new ArrayList<>();
        private final Random random = new Random();
        private final Timer animationTimer;
        private double scanY = 0;

        AnimatedBackdrop() {
            setOpaque(true);
            for (int i = 0; i < 58; i++) {
                particles.add(new Particle(random));
            }

            animationTimer = new Timer(34, e -> {
                int w = Math.max(1, getWidth());
                int h = Math.max(1, getHeight());

                for (Particle particle : particles) {
                    particle.x += particle.drift;
                    particle.y += particle.speed;

                    if (particle.y > h + 5) {
                        particle.y = -5;
                        particle.x = random.nextInt(w);
                    }
                    if (particle.x < -5) {
                        particle.x = w + 5;
                    } else if (particle.x > w + 5) {
                        particle.x = -5;
                    }
                }

                scanY += 1.15;
                if (scanY > h) {
                    scanY = 0;
                }
                repaint();
            });
            animationTimer.start();
        }

        void stopAnimation() {
            animationTimer.stop();
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);

            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            GradientPaint base = new GradientPaint(
                    0, 0, new Color(4, 10, 25),
                    w, h, new Color(4, 25, 42));
            g2.setPaint(base);
            g2.fillRect(0, 0, w, h);

            float radius = Math.max(w, h) * 0.72f;
            if (radius > 0) {
                Point2D center = new Point2D.Float(w * 0.78f, h * 0.30f);
                g2.setPaint(new java.awt.RadialGradientPaint(
                        center, radius,
                        new float[]{0f, 1f},
                        new Color[]{
                            new Color(0, 155, 220, 48),
                            new Color(0, 155, 220, 0)
                        }));
                g2.fillRect(0, 0, w, h);
            }

            // Subtle technical grid.
            g2.setStroke(new BasicStroke(1f));
            g2.setColor(new Color(35, 130, 165, 22));
            int grid = 54;
            for (int x = 0; x < w; x += grid) {
                g2.drawLine(x, 0, x, h);
            }
            for (int y = 0; y < h; y += grid) {
                g2.drawLine(0, y, w, y);
            }

            // Slow scanning light.
            g2.setColor(new Color(0, 220, 255, 17));
            g2.fillRect(0, (int) scanY, w, 2);

            // Floating particles.
            for (Particle particle : particles) {
                g2.setColor(new Color(75, 220, 255, particle.alpha));
                g2.fillOval((int) particle.x, (int) particle.y,
                        particle.size, particle.size);
            }

            // Decorative corner frame.
            g2.setStroke(new BasicStroke(1.4f));
            g2.setColor(new Color(0, 220, 255, 65));
            int m = 24;
            int len = 58;
            g2.drawLine(m, m, m + len, m);
            g2.drawLine(m, m, m, m + len);
            g2.drawLine(w - m, h - m, w - m - len, h - m);
            g2.drawLine(w - m, h - m, w - m, h - m - len);

            g2.dispose();
        }
    }

    private static final class Particle {
        double x;
        double y;
        double drift;
        double speed;
        int size;
        int alpha;

        Particle(Random random) {
            x = random.nextDouble() * 1600;
            y = random.nextDouble() * 1000;
            drift = (random.nextDouble() - 0.5) * 0.35;
            speed = 0.18 + random.nextDouble() * 0.62;
            size = 1 + random.nextInt(3);
            alpha = 35 + random.nextInt(95);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            WelcomeFrameV2 frame = new WelcomeFrameV2();
            frame.setVisible(true);
        });
    }
}
