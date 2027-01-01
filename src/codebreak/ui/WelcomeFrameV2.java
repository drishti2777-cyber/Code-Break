package codebreak.ui;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.RoundRectangle2D;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.AbstractAction;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/**
 * CODEBREAK 2.0 - animated cyber escape welcome screen.
 *
 * The original WelcomeFrame is preserved. This redesigned screen is the
 * application's entry point on feature/welcome-screen-v2.
 */
public class WelcomeFrameV2 extends JFrame {

    private static final Color CYAN = new Color(0, 225, 255);
    private static final Color CYAN_BRIGHT = new Color(0, 238, 255);
    private static final Color PURPLE = new Color(169, 75, 255);
    private static final Color VIOLET = new Color(218, 65, 255);
    private static final Color WHITE = new Color(241, 247, 255);
    private static final Color MUTED = new Color(174, 196, 224);

    private final DesignPanel designPanel = new DesignPanel();

    public WelcomeFrameV2() {
        super("CODEBREAK | Cyber Escape Protocol");

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setUndecorated(true);
        setMinimumSize(new Dimension(1050, 680));
        setSize(1648, 926);
        setLocationRelativeTo(null);

        setContentPane(designPanel);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Full-screen design has no title bar; Escape closes the welcome screen.
        designPanel.getInputMap(JPanel.WHEN_IN_FOCUSED_WINDOW)
                .put(KeyStroke.getKeyStroke("ESCAPE"), "closeWelcome");
        designPanel.getActionMap().put("closeWelcome", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dispose();
            }
        });
    }

    private void openLogin() {
        LoginFrame login = new LoginFrame();
        login.setLocationRelativeTo(this);
        login.setVisible(true);
        dispose();
    }

    private final class DesignPanel extends JPanel {

        private final ArrayList<Particle> particles = new ArrayList<>();
        private final Random random = new Random();
        private final Timer animationTimer;

        private final BrandPanel brand = new BrandPanel();
        private final StatusPanel status = new StatusPanel();
        private final EyebrowPanel eyebrow =
                new EyebrowPanel("INTERACTIVE CYBERSECURITY ADVENTURE");
        private final LogoPanel logo = new LogoPanel();
        private final DescriptionPanel description = new DescriptionPanel();
        private final InitializeButton initializeButton = new InitializeButton();
        private final HowItWorksPanel howItWorks = new HowItWorksPanel();
        private final MissionPanel missionPanel = new MissionPanel();
        private final AccessStrip accessStrip = new AccessStrip();
        private final FooterPanel footer = new FooterPanel();

        private double scanY;
        private double pulse;

        DesignPanel() {
            setLayout(null);
            setOpaque(true);

            add(brand);
            add(status);
            add(eyebrow);
            add(logo);
            add(description);
            add(initializeButton);
            add(howItWorks);
            add(missionPanel);
            add(accessStrip);
            add(footer);

            initializeButton.addActionListener(e -> openLogin());

            for (int i = 0; i < 68; i++) {
                particles.add(new Particle(random));
            }

            animationTimer = new Timer(32, e -> {
                int w = Math.max(1, getWidth());
                int h = Math.max(1, getHeight());

                for (Particle p : particles) {
                    p.x += p.drift;
                    p.y += p.speed;
                    if (p.y > h + 4) {
                        p.y = -4;
                        p.x = random.nextInt(w);
                    }
                    if (p.x < -4) p.x = w + 4;
                    if (p.x > w + 4) p.x = -4;
                }

                scanY += 1.0;
                if (scanY > h) scanY = 0;
                pulse += 0.045;
                repaint();
            });
            animationTimer.start();
        }

        @Override
        public void doLayout() {
            int w = getWidth();
            int h = getHeight();
            if (w <= 0 || h <= 0) return;

            // Two-column composition follows the supplied 16:9 visual sample.
            int marginX = Math.max(30, (int) (w * 0.035));
            int headerY = Math.max(20, (int) (h * 0.035));
            int headerH = Math.max(52, (int) (h * 0.075));

            brand.setBounds(marginX + 14, headerY, (int) (w * 0.27), headerH);
            status.setBounds(w - marginX - (int) (w * 0.145), headerY,
                    (int) (w * 0.145), headerH);

            int leftX = (int) (w * 0.035);
            int leftW = (int) (w * 0.455);
            int rightX = (int) (w * 0.515);
            int rightW = (int) (w * 0.455);

            eyebrow.setBounds(leftX + 10, (int) (h * 0.145),
                    leftW - 18, (int) (h * 0.055));
            logo.setBounds(leftX + 8, (int) (h * 0.225),
                    leftW - 18, (int) (h * 0.185));
            description.setBounds(leftX + 10, (int) (h * 0.455),
                    leftW - 18, (int) (h * 0.145));
            initializeButton.setBounds(leftX + 35, (int) (h * 0.625),
                    Math.min((int) (w * 0.34), leftW - 80), (int) (h * 0.095));
            howItWorks.setBounds(leftX, (int) (h * 0.755),
                    leftW - 4, (int) (h * 0.145));

            int missionY = (int) (h * 0.132);
            int missionH = (int) (h * 0.685);
            missionPanel.setBounds(rightX, missionY, rightW, missionH);

            accessStrip.setBounds(
                    rightX + (int) (rightW * 0.12),
                    (int) (h * 0.842),
                    (int) (rightW * 0.76),
                    (int) (h * 0.085));

            footer.setBounds(marginX, (int) (h * 0.944),
                    w - (2 * marginX), Math.max(22, (int) (h * 0.035)));
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);

            Graphics2D g2 = (Graphics2D) graphics.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            g2.setPaint(new GradientPaint(0, 0,
                    new Color(3, 10, 27), w, h,
                    new Color(3, 27, 48)));
            g2.fillRect(0, 0, w, h);

            // Atmospheric cyan light behind the mission area.
            g2.setColor(new Color(0, 115, 185, 24));
            g2.fillOval((int) (w * 0.48), (int) (h * 0.05),
                    (int) (w * 0.62), (int) (h * 0.90));
            g2.setColor(new Color(88, 34, 190, 16));
            g2.fillOval((int) (w * 0.55), (int) (h * 0.57),
                    (int) (w * 0.48), (int) (h * 0.42));

            // Blueprint grid.
            int grid = Math.max(38, (int) (w / 31.0));
            g2.setStroke(new BasicStroke(1f));
            g2.setColor(new Color(58, 136, 176, 22));
            for (int x = 0; x < w; x += grid) g2.drawLine(x, 0, x, h);
            for (int y = 0; y < h; y += grid) g2.drawLine(0, y, w, y);

            // Circuit traces along the top and lower edges.
            drawCircuitTraces(g2, w, h);

            // Soft scanning beam.
            g2.setColor(new Color(0, 220, 255, 13));
            g2.fillRect(0, (int) scanY, w, 2);

            // Floating particles.
            for (Particle p : particles) {
                int alpha = p.alpha;
                g2.setColor(new Color(64, 219, 255, alpha));
                g2.fill(new Ellipse2D.Double(p.x, p.y, p.size, p.size));
            }

            // Corner accents.
            drawCorner(g2, 0, 0, 1, 1, CYAN);
            drawCorner(g2, w, 0, -1, 1, CYAN);
            drawCorner(g2, 0, h, 1, -1, PURPLE);
            drawCorner(g2, w, h, -1, -1, PURPLE);

            g2.dispose();
        }

        private void drawCircuitTraces(Graphics2D g2, int w, int h) {
            g2.setStroke(new BasicStroke(1.2f));
            g2.setColor(new Color(0, 155, 220, 42));

            int[] xs = {0, (int) (w * .18), (int) (w * .22),
                        (int) (w * .36), (int) (w * .40)};
            int[] ys = {18, 18, 46, 46, 18};
            for (int i = 0; i < xs.length - 1; i++) {
                g2.drawLine(xs[i], ys[i], xs[i + 1], ys[i + 1]);
            }

            int y = (int) (h * .965);
            g2.setColor(new Color(0, 160, 220, 38));
            g2.drawLine(0, y, (int) (w * .28), y);
            g2.drawLine((int) (w * .28), y, (int) (w * .32), y - 24);
            g2.drawLine((int) (w * .32), y - 24, (int) (w * .43), y - 24);
            g2.setColor(new Color(158, 56, 255, 45));
            g2.drawLine((int) (w * .40), h - 1, (int) (w * .47), h - 1);
            g2.drawLine((int) (w * .47), h - 1, (int) (w * .50), h - 28);
            g2.drawLine((int) (w * .50), h - 28, (int) (w * .62), h - 28);
        }

        private void drawCorner(Graphics2D g2, int x, int y,
                                int dx, int dy, Color color) {
            g2.setStroke(new BasicStroke(3f));
            g2.setColor(new Color(color.getRed(), color.getGreen(),
                    color.getBlue(), 165));
            Path2D p = new Path2D.Double();
            p.moveTo(x, y + dy * 25);
            p.lineTo(x, y);
            p.lineTo(x + dx * 28, y);
            g2.draw(p);
            g2.setStroke(new BasicStroke(1f));
            g2.setColor(new Color(color.getRed(), color.getGreen(),
                    color.getBlue(), 85));
            g2.drawLine(x + dx * 8, y + dy * 10,
                    x + dx * 8, y + dy * 38);
        }
    }

    private static final class BrandPanel extends JPanel {
        BrandPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int box = Math.min(54, getHeight() - 4);
            g.setColor(new Color(0, 205, 245, 28));
            g.fillRoundRect(0, 0, box, box, 8, 8);
            g.setColor(new Color(0, 220, 255, 190));
            g.setStroke(new BasicStroke(1.4f));
            g.drawRoundRect(0, 0, box, box, 8, 8);
            g.setFont(new Font("Segoe UI", Font.BOLD, Math.max(15, box / 2)));
            g.setColor(CYAN);
            drawCentered(g, "CB", 0, 0, box, box + 1);

            int tx = box + 18;
            g.setFont(new Font("Segoe UI", Font.BOLD, 16));
            g.setColor(WHITE);
            g.drawString("CODEBREAK", tx, 20);
            g.setFont(new Font("Segoe UI", Font.PLAIN, 9));
            g.setColor(MUTED);
            g.drawString("CYBER ESCAPE PROTOCOL", tx, 38);
            g.dispose();
        }
    }

    private static final class StatusPanel extends JPanel {
        StatusPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int h = Math.min(44, getHeight() - 4);
            int y = (getHeight() - h) / 2;
            g.setColor(new Color(2, 23, 40, 170));
            g.fillRoundRect(0, y, getWidth() - 2, h, 9, 9);
            g.setColor(new Color(0, 225, 255, 100));
            g.drawRoundRect(0, y, getWidth() - 2, h, 9, 9);
            g.setColor(new Color(73, 246, 165));
            g.fill(new Ellipse2D.Double(22, y + h / 2.0 - 3, 6, 6));
            g.setFont(new Font("Segoe UI", Font.BOLD, 11));
            g.setColor(new Color(203, 226, 244));
            g.drawString("SYSTEM READY", 38, y + h / 2 + 4);
            g.dispose();
        }
    }

    private static final class EyebrowPanel extends JPanel {
        private final String text;

        EyebrowPanel(String text) {
            this.text = text;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int s = Math.min(20, getHeight() - 6);
            int y = (getHeight() - s) / 2;
            drawShield(g, 3, y, s, CYAN);
            g.setFont(new Font("Segoe UI", Font.BOLD, 13));
            g.setColor(CYAN);
            g.drawString(text, s + 17, getHeight() / 2 + 5);
            g.dispose();
        }

        private void drawShield(Graphics2D g, int x, int y, int s, Color color) {
            // Keep every coordinate integer for Graphics.drawLine(int, int, int, int).
            int midX = x + s / 2;
            int crossY = y + (s * 45) / 100;

            Path2D shield = new Path2D.Double();
            shield.moveTo(midX, y);
            shield.lineTo(x + (s * 90) / 100, y + (s * 16) / 100);
            shield.lineTo(x + (s * 84) / 100, y + (s * 63) / 100);
            shield.lineTo(midX, y + s);
            shield.lineTo(x + (s * 16) / 100, y + (s * 63) / 100);
            shield.lineTo(x + (s * 10) / 100, y + (s * 16) / 100);
            shield.closePath();

            g.setColor(new Color(0, 225, 255, 26));
            g.fill(shield);
            g.setColor(color);
            g.setStroke(new BasicStroke(1.5f));
            g.draw(shield);

            g.drawLine(midX, y + 5, midX, y + s - 5);
            g.drawLine(x + 5, crossY, x + s - 5, crossY);
        }
    }

    private static final class LogoPanel extends JPanel {
        LogoPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            // Speed lines behind the title.
            for (int i = 0; i < 8; i++) {
                int yy = (int) (h * .32) + i * 7;
                int alpha = Math.max(8, 55 - i * 5);
                g.setColor(new Color(0, 175, 235, alpha));
                g.fillRect(0, yy, w - (i * 13), 1);
            }

            String first = "CODE";
            String second = "BREAK";
            int size = Math.max(38, Math.min(70, (int) (h * .55)));
            Font font = new Font("Segoe UI Black", Font.BOLD | Font.ITALIC, size);
            g.setFont(font);
            FontMetrics fm = g.getFontMetrics();
            int titleY = Math.min(h - 44, (int) (h * .61));
            int x = 8;

            g.setColor(new Color(0, 210, 255, 35));
            g.drawString(first + second, x + 4, titleY + 3);
            g.setColor(WHITE);
            g.drawString(first, x, titleY);
            x += fm.stringWidth(first);
            g.setColor(CYAN_BRIGHT);
            g.drawString(second, x, titleY);

            int lineY = titleY + 17;
            g.setStroke(new BasicStroke(2.2f));
            g.setColor(new Color(0, 220, 255, 200));
            g.drawLine(8, lineY + 23, Math.min(w - 8, 480), lineY + 23);
            g.setColor(new Color(0, 220, 255, 90));
            g.drawLine(8, lineY + 28, Math.min(w - 8, 530), lineY + 28);

            g.setFont(new Font("Segoe UI", Font.BOLD, Math.max(15, size / 3)));
            g.setColor(new Color(203, 218, 239));
            g.drawString("T H I N K .   D E C O D E .   E S C A P E .",
                    12, lineY + 7);
            g.dispose();
        }
    }

    private static final class DescriptionPanel extends JPanel {
        DescriptionPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            Path2D p = new Path2D.Double();
            p.moveTo(22, 1);
            p.lineTo(w - 25, 1);
            p.lineTo(w - 1, 20);
            p.lineTo(w - 1, h - 20);
            p.lineTo(w - 25, h - 1);
            p.lineTo(1, h - 1);
            p.lineTo(1, 20);
            p.closePath();

            g.setColor(new Color(1, 19, 39, 115));
            g.fill(p);
            g.setColor(new Color(0, 187, 245, 175));
            g.setStroke(new BasicStroke(1.4f));
            g.draw(p);

            int fontSize = Math.max(13, Math.min(19, h / 5));
            g.setFont(new Font("Segoe UI", Font.PLAIN, fontSize));
            g.setColor(new Color(204, 220, 241));
            int x = 34;
            int line = Math.max(23, fontSize + 9);
            int y = (h - line * 3) / 2 + fontSize;
            g.drawString("Step into a digital mystery where every clue matters.", x, y);
            g.drawString("Explore hidden objects, solve logic challenges,", x, y + line);
            g.drawString("and unlock your way through the unknown.", x, y + line * 2);
            g.dispose();
        }
    }

    private static final class InitializeButton extends JButton {
        private boolean hovering;

        InitializeButton() {
            setText("");
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            setToolTipText("Continue to player login");
            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override public void mouseEntered(java.awt.event.MouseEvent e) {
                    hovering = true;
                    repaint();
                }
                @Override public void mouseExited(java.awt.event.MouseEvent e) {
                    hovering = false;
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();

            Path2D shape = bevelShape(7, 2, w - 14, h - 4, 20);
            if (hovering) {
                g.setColor(new Color(0, 210, 255, 75));
                g.setStroke(new BasicStroke(13f));
                g.draw(shape);
            }

            g.setColor(new Color(0, 205, 255, 45));
            g.fill(bevelShape(0, 0, w, h, 24));

            g.setPaint(new GradientPaint(0, 0,
                    new Color(0, 238, 255), 0, h,
                    new Color(0, 123, 218)));
            g.fill(shape);

            g.setStroke(new BasicStroke(2.4f));
            g.setColor(new Color(57, 235, 255));
            g.draw(shape);
            g.setStroke(new BasicStroke(1.1f));
            g.setColor(new Color(0, 30, 83, 210));
            g.draw(bevelShape(13, 8, w - 26, h - 16, 17));

            // Play icon.
            int cy = h / 2;
            Path2D play = new Path2D.Double();
            play.moveTo(28, cy - 10);
            play.lineTo(28, cy + 10);
            play.lineTo(45, cy);
            play.closePath();
            g.setColor(new Color(0, 40, 85));
            g.fill(play);

            String text = "INITIALIZE EXPERIENCE  →";
            g.setFont(new Font("Segoe UI", Font.BOLD, Math.max(14, h / 4)));
            g.setColor(new Color(250, 253, 255));
            FontMetrics fm = g.getFontMetrics();
            int tx = (w - fm.stringWidth(text)) / 2 + 10;
            g.drawString(text, tx, cy + fm.getAscent() / 2 - 1);
            g.dispose();
        }

        private Path2D bevelShape(double x, double y, double w, double h, double cut) {
            Path2D p = new Path2D.Double();
            p.moveTo(x + cut, y);
            p.lineTo(x + w - cut, y);
            p.lineTo(x + w, y + h / 2);
            p.lineTo(x + w - cut, y + h);
            p.lineTo(x + cut, y + h);
            p.lineTo(x, y + h / 2);
            p.closePath();
            return p;
        }
    }

    private static final class HowItWorksPanel extends JPanel {
        HowItWorksPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();

            Path2D outline = new Path2D.Double();
            outline.moveTo(18, 1);
            outline.lineTo(w - 21, 1);
            outline.lineTo(w - 1, 19);
            outline.lineTo(w - 1, h - 19);
            outline.lineTo(w - 20, h - 1);
            outline.lineTo(1, h - 1);
            outline.lineTo(1, 19);
            outline.closePath();

            g.setColor(new Color(2, 19, 38, 150));
            g.fill(outline);
            g.setColor(new Color(0, 180, 240, 140));
            g.setStroke(new BasicStroke(1.2f));
            g.draw(outline);

            g.setFont(new Font("Segoe UI", Font.BOLD, 15));
            g.setColor(new Color(161, 226, 250));
            g.drawString("HOW IT WORKS", 18, 26);

            // Info symbol, not a missing-glyph box.
            int ix = 174;
            g.setColor(CYAN);
            g.setStroke(new BasicStroke(1.5f));
            g.draw(new Ellipse2D.Double(ix, 10, 18, 18));
            g.setFont(new Font("Segoe UI", Font.BOLD, 12));
            g.drawString("i", ix + 7, 24);

            int colW = w / 3;
            int iconY = Math.max(52, h / 2 + 1);
            drawMagnifier(g, colW / 2 - 10, iconY - 15, 30);
            drawBrain(g, colW + colW / 2 - 16, iconY - 17, 34);
            drawTrophy(g, colW * 2 + colW / 2 - 16, iconY - 17, 34);

            g.setColor(new Color(0, 225, 255, 230));
            g.setStroke(new BasicStroke(2.4f));
            drawArrow(g, colW - 25, iconY + 10);
            drawArrow(g, colW * 2 - 25, iconY + 10);

            g.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            g.setColor(WHITE);
            drawCentered(g, "Find Clues", 0, iconY + 26, colW, 24);
            drawCentered(g, "Solve Puzzles", colW, iconY + 26, colW, 24);
            drawCentered(g, "Escape & Earn XP", colW * 2, iconY + 26, colW, 24);
            g.dispose();
        }

        private void drawMagnifier(Graphics2D g, int x, int y, int s) {
            g.setColor(CYAN);
            g.setStroke(new BasicStroke(3f));
            g.draw(new Ellipse2D.Double(x, y, s * .62, s * .62));
            g.drawLine(x + (int) (s * .52), y + (int) (s * .52),
                    x + s, y + s);
            g.setStroke(new BasicStroke(1.2f));
            g.draw(new Ellipse2D.Double(x + 4, y + 4, s * .42, s * .42));
        }

        private void drawBrain(Graphics2D g, int x, int y, int s) {
            g.setColor(CYAN);
            g.setStroke(new BasicStroke(2f));
            g.drawOval(x + 3, y + 4, 13, 15);
            g.drawOval(x + 15, y + 4, 13, 15);
            g.drawOval(x, y + 13, 14, 14);
            g.drawOval(x + 17, y + 13, 14, 14);
            g.drawLine(x + 16, y + 3, x + 16, y + 29);
            g.drawLine(x + 5, y + 9, x + 13, y + 14);
            g.drawLine(x + 27, y + 9, x + 19, y + 14);
            g.drawArc(x + 8, y + 17, 16, 11, 185, 170);
        }

        private void drawTrophy(Graphics2D g, int x, int y, int s) {
            g.setColor(CYAN);
            g.setStroke(new BasicStroke(2.5f));
            g.drawArc(x + 2, y + 1, 12, 17, 270, 180);
            g.drawArc(x + 17, y + 1, 12, 17, 90, 180);
            g.drawLine(x + 8, y + 2, x + 23, y + 2);
            g.drawLine(x + 8, y + 2, x + 10, y + 15);
            g.drawLine(x + 23, y + 2, x + 21, y + 15);
            g.drawArc(x + 9, y + 8, 14, 15, 180, 180);
            g.drawLine(x + 16, y + 23, x + 16, y + 29);
            g.drawLine(x + 9, y + 30, x + 23, y + 30);
            g.drawLine(x + 12, y + 24, x + 20, y + 24);
        }

        private void drawArrow(Graphics2D g, int x, int y) {
            g.drawLine(x - 4, y - 8, x + 4, y);
            g.drawLine(x + 4, y, x - 4, y + 8);
        }
    }

    private static final class MissionPanel extends JPanel {
        private final JLabel banner = new JLabel("YOUR NEXT ADVENTURE",
                SwingConstants.CENTER);
        private final JLabel heading = new JLabel("THE SYSTEM IS LOCKED.",
                SwingConstants.CENTER);
        private final JLabel description = new JLabel(
                "<html><center>Your mission is to investigate, think critically, "
                + "and recover the<br>hidden access sequence.</center></html>",
                SwingConstants.CENTER);

        private final MissionStepCard observe = new MissionStepCard(
                "01", "OBSERVE", "Search the environment for clues.",
                MissionStepCard.EYE, CYAN);
        private final MissionStepCard decode = new MissionStepCard(
                "02", "DECODE", "Solve puzzles and connect evidence.",
                MissionStepCard.CODE, PURPLE);
        private final MissionStepCard escape = new MissionStepCard(
                "03", "ESCAPE", "Unlock the next stage of the mission.",
                MissionStepCard.RUNNER, VIOLET);

        MissionPanel() {
            setOpaque(false);
            setLayout(null);

            banner.setFont(new Font("Segoe UI", Font.BOLD, 15));
            banner.setForeground(CYAN);
            heading.setFont(new Font("Segoe UI", Font.BOLD, 25));
            heading.setForeground(WHITE);
            description.setFont(new Font("Segoe UI", Font.PLAIN, 14));
            description.setForeground(MUTED);

            add(banner);
            add(heading);
            add(description);
            add(observe);
            add(decode);
            add(escape);
        }

        @Override
        public void doLayout() {
            int w = getWidth();
            int h = getHeight();
            banner.setBounds(w / 4, 12, w / 2, 38);
            heading.setBounds(24, 62, w - 48, 40);
            description.setBounds(24, 105, w - 48, 53);

            int pad = Math.max(24, (int) (w * .055));
            int cardW = w - pad * 2;
            int cardH = Math.max(78, (int) (h * .17));
            int gap = Math.max(12, (int) (h * .035));
            int cardY = (int) (h * .285);

            observe.setBounds(pad, cardY, cardW, cardH);
            decode.setBounds(pad, cardY + cardH + gap, cardW, cardH);
            escape.setBounds(pad, cardY + (cardH + gap) * 2, cardW, cardH);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();

            Path2D frame = new Path2D.Double();
            frame.moveTo(30, 1);
            frame.lineTo(w - 36, 1);
            frame.lineTo(w - 7, 29);
            frame.lineTo(w - 7, h - 29);
            frame.lineTo(w - 36, h - 1);
            frame.lineTo(30, h - 1);
            frame.lineTo(1, h - 29);
            frame.lineTo(1, 29);
            frame.closePath();

            g.setColor(new Color(2, 12, 31, 228));
            g.fill(frame);
            g.setStroke(new BasicStroke(3f));
            g.setColor(new Color(0, 180, 255, 115));
            g.draw(frame);
            g.setStroke(new BasicStroke(1.2f));
            g.setColor(new Color(0, 222, 255, 105));
            g.draw(new RoundRectangle2D.Double(12, 12, w - 25, h - 25, 18, 18));

            // Decorative top tabs framing the mission heading.
            g.setColor(new Color(0, 220, 255, 150));
            g.setStroke(new BasicStroke(2.2f));
            g.drawLine(24, 27, 110, 27);
            g.drawLine(w - 110, 27, w - 24, 27);
            g.setColor(new Color(0, 220, 255, 75));
            g.drawLine(w / 2 - 110, 50, w / 2 + 110, 50);
            g.dispose();
        }
    }

    private static final class MissionStepCard extends JPanel {
        static final int EYE = 0;
        static final int CODE = 1;
        static final int RUNNER = 2;

        private final String number;
        private final String title;
        private final String detail;
        private final int iconType;
        private final Color accent;

        MissionStepCard(String number, String title, String detail,
                        int iconType, Color accent) {
            this.number = number;
            this.title = title;
            this.detail = detail;
            this.iconType = iconType;
            this.accent = accent;
            setOpaque(false);
            setToolTipText(title + " — " + detail);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            Path2D card = new Path2D.Double();
            card.moveTo(22, 1);
            card.lineTo(w - 22, 1);
            card.lineTo(w - 1, 22);
            card.lineTo(w - 1, h - 22);
            card.lineTo(w - 22, h - 1);
            card.lineTo(22, h - 1);
            card.lineTo(1, h - 22);
            card.lineTo(1, 22);
            card.closePath();

            g.setColor(new Color(3, 26, 54, 232));
            g.fill(card);
            g.setStroke(new BasicStroke(2f));
            g.setColor(new Color(accent.getRed(), accent.getGreen(),
                    accent.getBlue(), 225));
            g.draw(card);
            g.setStroke(new BasicStroke(1f));
            g.setColor(new Color(accent.getRed(), accent.getGreen(),
                    accent.getBlue(), 65));
            g.draw(new RoundRectangle2D.Double(8, 8, w - 17, h - 17, 16, 16));

            // Atmospheric light on the right side of each mission card.
            g.setColor(new Color(accent.getRed(), accent.getGreen(),
                    accent.getBlue(), 18));
            g.fillRect((int) (w * .72), 3, (int) (w * .25), h - 6);

            // Stage number.
            g.setFont(new Font("Segoe UI", Font.BOLD, Math.max(20, h / 3)));
            g.setColor(CYAN);
            g.drawString(number, 18, h / 2 + h / 10);

            // Hexagonal icon medallion.
            int iconSize = Math.min(h - 14, 76);
            int iconX = Math.max(68, (int) (w * .14));
            int iconY = (h - iconSize) / 2;
            drawHexMedallion(g, iconX, iconY, iconSize, accent);
            if (iconType == EYE) drawEye(g, iconX, iconY, iconSize, accent);
            if (iconType == CODE) drawCode(g, iconX, iconY, iconSize, accent);
            if (iconType == RUNNER) drawRunner(g, iconX, iconY, iconSize, accent);

            int textX = iconX + iconSize + 30;
            g.setFont(new Font("Segoe UI", Font.BOLD, Math.max(16, h / 4)));
            g.setColor(WHITE);
            g.drawString(title, textX, h / 2 - 1);
            g.setFont(new Font("Segoe UI", Font.PLAIN, Math.max(11, h / 7)));
            g.setColor(new Color(215, 229, 247));
            g.drawString(detail, textX, h / 2 + Math.max(20, h / 4));

            drawChevron(g, w - 42, h / 2 - 10, accent);

            // Subtle environment/portal geometry behind the chevron.
            g.setColor(new Color(accent.getRed(), accent.getGreen(),
                    accent.getBlue(), 45));
            g.setStroke(new BasicStroke(1f));
            int dx = w - 165;
            g.drawRect(dx, 17, 84, h - 34);
            g.drawLine(dx + 14, 23, dx + 14, h - 23);
            g.drawLine(dx + 72, 23, dx + 72, h - 23);

            g.dispose();
        }

        private void drawHexMedallion(Graphics2D g, int x, int y,
                                      int s, Color color) {
            Path2D hex = new Path2D.Double();
            hex.moveTo(x + s * .5, y);
            hex.lineTo(x + s, y + s * .25);
            hex.lineTo(x + s, y + s * .75);
            hex.lineTo(x + s * .5, y + s);
            hex.lineTo(x, y + s * .75);
            hex.lineTo(x, y + s * .25);
            hex.closePath();

            g.setColor(new Color(color.getRed(), color.getGreen(),
                    color.getBlue(), 24));
            g.fill(hex);
            g.setStroke(new BasicStroke(2f));
            g.setColor(new Color(color.getRed(), color.getGreen(),
                    color.getBlue(), 200));
            g.draw(hex);
        }

        private void drawEye(Graphics2D g, int x, int y, int s, Color c) {
            int cx = x + s / 2;
            int cy = y + s / 2;
            g.setColor(c);
            g.setStroke(new BasicStroke(3f));
            Path2D eye = new Path2D.Double();
            eye.moveTo(x + 10, cy);
            eye.quadTo(cx, y + 8, x + s - 10, cy);
            eye.quadTo(cx, y + s - 8, x + 10, cy);
            eye.closePath();
            g.draw(eye);
            g.draw(new Ellipse2D.Double(cx - 12, cy - 12, 24, 24));
            g.fill(new Ellipse2D.Double(cx - 4, cy - 4, 8, 8));
        }

        private void drawCode(Graphics2D g, int x, int y, int s, Color c) {
            int cy = y + s / 2;
            g.setColor(c);
            g.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));
            g.drawLine(x + 25, cy, x + 10, cy - 13);
            g.drawLine(x + 10, cy - 13, x + 25, cy - 26);
            g.drawLine(x + s - 25, cy, x + s - 10, cy - 13);
            g.drawLine(x + s - 10, cy - 13, x + s - 25, cy - 26);
            g.drawLine(x + s / 2 + 8, cy - 29, x + s / 2 - 8, cy + 29);
        }

        private void drawRunner(Graphics2D g, int x, int y, int s, Color c) {
            g.setColor(c);
            g.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));
            int cx = x + s / 2;
            g.fill(new Ellipse2D.Double(cx + 3, y + 10, 11, 11));
            g.drawLine(cx + 4, y + 25, cx - 5, y + 43);
            g.drawLine(cx - 1, y + 31, cx + 18, y + 35);
            g.drawLine(cx + 18, y + 35, cx + 27, y + 24);
            g.drawLine(cx - 5, y + 43, cx - 21, y + 57);
            g.drawLine(cx - 5, y + 43, cx + 12, y + 60);
            g.drawLine(cx + 3, y + 27, cx - 14, y + 22);
        }

        private void drawChevron(Graphics2D g, int x, int y, Color c) {
            g.setStroke(new BasicStroke(4f, BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));
            g.setColor(c);
            g.drawLine(x - 8, y - 12, x + 4, y);
            g.drawLine(x + 4, y, x - 8, y + 12);
        }
    }

    private static final class AccessStrip extends JPanel {
        AccessStrip() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();
            int y = h / 3;
            int stripH = h * 2 / 3;

            // Lock badge sits above the centred strip.
            int cx = w / 2;
            g.setColor(new Color(0, 210, 255, 26));
            g.fill(new Ellipse2D.Double(cx - 27, 0, 54, 54));
            g.setStroke(new BasicStroke(2.5f));
            g.setColor(new Color(0, 225, 255, 205));
            g.draw(new Ellipse2D.Double(cx - 27, 0, 54, 54));
            g.drawRoundRect(cx - 10, 17, 20, 19, 5, 5);
            g.drawArc(cx - 7, 8, 14, 20, 0, 180);
            g.fillOval(cx - 2, 23, 4, 4);
            g.drawLine(cx, 27, cx, 31);

            Path2D frame = new Path2D.Double();
            frame.moveTo(28, y);
            frame.lineTo(w - 28, y);
            frame.lineTo(w - 2, y + stripH / 2.0);
            frame.lineTo(w - 28, y + stripH);
            frame.lineTo(28, y + stripH);
            frame.lineTo(2, y + stripH / 2.0);
            frame.closePath();

            g.setColor(new Color(0, 25, 51, 242));
            g.fill(frame);
            g.setStroke(new BasicStroke(3f));
            g.setColor(CYAN);
            g.draw(frame);
            g.setStroke(new BasicStroke(1f));
            g.setColor(new Color(0, 228, 255, 100));
            g.draw(new RoundRectangle2D.Double(15, y + 7, w - 30,
                    stripH - 14, 15, 15));

            g.setFont(new Font("Segoe UI", Font.BOLD, Math.max(13, stripH / 3)));
            g.setColor(WHITE);
            String text = "ACCESS     •     LOGIC     •     DISCOVERY";
            drawCentered(g, text, 0, y + 1, w, stripH);
            g.dispose();
        }
    }

    private static final class FooterPanel extends JPanel {
        FooterPanel() {
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics graphics) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.setFont(new Font("Segoe UI", Font.PLAIN, 9));
            g.setColor(new Color(142, 169, 197));
            g.drawString("© CODEBREAK  -  THINK BEFORE YOU CLICK", 0, getHeight() - 4);
            String right = "DESKTOP EDITION  /  BUILD 02";
            FontMetrics fm = g.getFontMetrics();
            g.drawString(right, getWidth() - fm.stringWidth(right),
                    getHeight() - 4);
            g.dispose();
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
            drift = (random.nextDouble() - 0.5) * .32;
            speed = .15 + random.nextDouble() * .60;
            size = 1 + random.nextInt(3);
            alpha = 30 + random.nextInt(100);
        }
    }

    private static Path2D bevelShape(double x, double y, double w,
                                     double h, double cut) {
        Path2D p = new Path2D.Double();
        p.moveTo(x + cut, y);
        p.lineTo(x + w - cut, y);
        p.lineTo(x + w, y + h / 2);
        p.lineTo(x + w - cut, y + h);
        p.lineTo(x + cut, y + h);
        p.lineTo(x, y + h / 2);
        p.closePath();
        return p;
    }

    private static void drawCentered(Graphics2D g, String text,
                                     int x, int y, int width, int height) {
        FontMetrics fm = g.getFontMetrics();
        int tx = x + (width - fm.stringWidth(text)) / 2;
        int ty = y + (height - fm.getHeight()) / 2 + fm.getAscent();
        g.drawString(text, tx, ty);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            WelcomeFrameV2 frame = new WelcomeFrameV2();
            frame.setVisible(true);
        });
    }
}
