
package codebreak.ui;

import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.*;

public class Scene1PortalPanel extends JPanel {

    private final BufferedImage bgImage;
    private final JButton enterPortalBtn;

    private static final double BTN_X_RATIO = 0.092;
    private static final double BTN_Y_RATIO = 0.672;
    private static final double BTN_W_RATIO = 0.193;
    private static final double BTN_H_RATIO = 0.075;

    public Scene1PortalPanel(Runnable onEnterPortal) {

        setLayout(null);

        bgImage = loadScene1Image();

        enterPortalBtn = new JButton("ENTER THE PORTAL  >>");

        enterPortalBtn.setFont(
                new Font("Monospaced", Font.BOLD, 16)
        );

        enterPortalBtn.setForeground(Color.WHITE);
        enterPortalBtn.setContentAreaFilled(false);
        enterPortalBtn.setBorderPainted(false);
        enterPortalBtn.setFocusPainted(false);
        enterPortalBtn.setOpaque(false);

        enterPortalBtn.setCursor(
                Cursor.getPredefinedCursor(
                        Cursor.HAND_CURSOR
                )
        );

        // HOVER EFFECT

        enterPortalBtn.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseEntered(MouseEvent e) {

                enterPortalBtn.setForeground(
                        new Color(216, 180, 254)
                );
            }

            @Override
            public void mouseExited(MouseEvent e) {

                enterPortalBtn.setForeground(Color.WHITE);
            }
        });

        // BUTTON ACTION

        enterPortalBtn.addActionListener(e -> {

            if (onEnterPortal != null) {
                onEnterPortal.run();
            }
        });

        add(enterPortalBtn);

        // RESPONSIVE BUTTON POSITION

        addComponentListener(new ComponentAdapter() {

            @Override
            public void componentResized(ComponentEvent e) {

                layoutPortalButton();
            }
        });

        layoutPortalButton();
    }

    // LOAD PORTAL BACKGROUND IMAGE

    private BufferedImage loadScene1Image() {

        try {

            URL imageURL = getClass().getResource(
                    "/codebreak/ui/level3(1).png"
            );

            if (imageURL == null) {

                System.out.println(
                        "PORTAL IMAGE NOT FOUND!"
                );

                return null;
            }

            BufferedImage img = ImageIO.read(imageURL);

            if (img == null) {

                System.out.println(
                        "PORTAL IMAGE FORMAT NOT SUPPORTED!"
                );

                return null;
            }

            System.out.println(
                    "LEVEL 3 PORTAL IMAGE LOADED SUCCESSFULLY!"
            );

            return img;

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }

    // RESPONSIVE BUTTON LAYOUT

    private void layoutPortalButton() {

        int w = getWidth();
        int h = getHeight();

        if (w <= 0 || h <= 0) {
            return;
        }

        int bx = (int) (w * BTN_X_RATIO);
        int by = (int) (h * BTN_Y_RATIO);
        int bw = (int) (w * BTN_W_RATIO);
        int bh = (int) (h * BTN_H_RATIO);

        enterPortalBtn.setBounds(
                bx,
                by,
                bw,
                bh
        );

        float fontSize = Math.max(
                12f,
                Math.min(20f, bh * 0.34f)
        );

        enterPortalBtn.setFont(
                enterPortalBtn.getFont().deriveFont(
                        Font.BOLD,
                        fontSize
                )
        );
    }

    // DRAW BACKGROUND

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_INTERPOLATION,
                RenderingHints.VALUE_INTERPOLATION_BILINEAR
        );

        if (bgImage != null) {

            g2.drawImage(
                    bgImage,
                    0,
                    0,
                    getWidth(),
                    getHeight(),
                    this
            );

        } else {

            g2.setColor(
                    new Color(14, 14, 32)
            );

            g2.fillRect(
                    0,
                    0,
                    getWidth(),
                    getHeight()
            );

            g2.setColor(Color.YELLOW);

            g2.setFont(
                    new Font("Monospaced", Font.BOLD, 15)
            );

            g2.drawString(
                    "level3(1).png not found!",
                    30,
                    40
            );
        }

        g2.dispose();
    }
}
