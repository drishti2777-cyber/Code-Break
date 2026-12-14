/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author drishti
 */


package codebreak.ui;

import java.awt.*;
import javax.swing.border.AbstractBorder;

public class NeonBorder extends AbstractBorder {

    @Override
    public void paintBorder(Component c, Graphics g,
            int x, int y, int width, int height) {

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
            RenderingHints.KEY_ANTIALIASING,
            RenderingHints.VALUE_ANTIALIAS_ON
        );

        // Outer cyan glow
        g2.setColor(new Color(0, 229, 255, 35));
        g2.setStroke(new BasicStroke(10));
        g2.drawRoundRect(x + 5, y + 5,
                width - 11, height - 11, 25, 25);

        // Middle glow
        g2.setColor(new Color(0, 229, 255, 100));
        g2.setStroke(new BasicStroke(5));
        g2.drawRoundRect(x + 5, y + 5,
                width - 11, height - 11, 25, 25);

        // Bright cyan outline
        g2.setColor(new Color(0, 229, 255));
        g2.setStroke(new BasicStroke(2));
        g2.drawRoundRect(x + 5, y + 5,
                width - 11, height - 11, 25, 25);

        g2.dispose();
    }
}
