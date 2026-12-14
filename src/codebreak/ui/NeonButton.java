/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package codebreak.ui;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 *
 * @author drishti
 */
public class NeonButton extends JButton {
    private boolean hovering = false;
 public NeonButton(String text) {
        super(text);

        setFont(new Font("Segoe UI", Font.BOLD, 19));
        setForeground(Color.WHITE);
        setFocusPainted(false);
        setBorderPainted(false);
        setContentAreaFilled(false);
        setOpaque(false);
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

    int w = getWidth();
    int h = getHeight();

    // Sleek button with slightly cut corners
    // Pointed futuristic side corners
int cut = 25;

Polygon shape = new Polygon(
    new int[]{cut, w-cut, w, w-cut, cut, 0},
    new int[]{2, 2, h/2, h-2, h-2, h/2},
    6
);

    // Cyan glow on hover
    if (hovering) {
        g2.setColor(new Color(0, 200, 255, 90));
        g2.setStroke(new BasicStroke(12));
        g2.drawPolygon(shape);
    }

    // Bright cyan gradient background
    GradientPaint cyan = new GradientPaint(
        0, 0,
        new Color(0, 245, 255),
        0, h,
        new Color(0, 155, 210)
    );

    g2.setPaint(cyan);
    g2.fillPolygon(shape);

    // Glossy top reflection
    g2.setColor(hovering
        ? new Color(0, 25, 50)
        : new Color(0, 45, 70));
    g2.setStroke(new BasicStroke(5f));
    g2.drawPolygon(shape);

    // Black bold text
    g2.setFont(getFont());
    g2.setColor(Color.BLACK);

    FontMetrics fm = g2.getFontMetrics();
    String text = getText();

    int tx = (w - fm.stringWidth(text)) / 2;
    int ty = (h - fm.getHeight()) / 2 + fm.getAscent();

    g2.drawString(text, tx, ty);

    g2.dispose();
}
}