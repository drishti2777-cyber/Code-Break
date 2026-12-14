/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package codebreak.ui;

/**
 *
 * @author drishti
 */


import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class CompletionFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CompletionFrame.class.getName());

    /**
     * Creates new form CompletionFrame
     */
 public CompletionFrame(int score) {

        setTitle("Level Completed");
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(new Color(7, 21, 46));

        // MAIN TITLE
        JLabel title = new JLabel("LEVEL COMPLETED!");
        title.setBounds(150, 65, 700, 65);
        title.setFont(new Font("Arial", Font.BOLD, 42));
        title.setForeground(new Color(168, 85, 255));
        title.setHorizontalAlignment(JLabel.CENTER);

        // LEVEL NAME
        JLabel subtitle = new JLabel("PASSWORD DETECTIVE");
        subtitle.setBounds(150, 140, 700, 40);
        subtitle.setFont(new Font("Arial", Font.BOLD, 25));
        subtitle.setForeground(Color.WHITE);
        subtitle.setHorizontalAlignment(JLabel.CENTER);

        // PERFORMANCE BASED STARS
StarRatingPanel starPanel = new StarRatingPanel(score);
starPanel.setBounds(300, 220, 400, 100);
panel.add(starPanel);

        // SCORE
        JLabel scoreLabel = new JLabel("YOUR SCORE: " + score + " / 5");
        scoreLabel.setBounds(150, 330, 700, 50);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 30));
        scoreLabel.setForeground(Color.WHITE);
        scoreLabel.setHorizontalAlignment(JLabel.CENTER);

        // MESSAGE
        JLabel message = new JLabel(
            score >= 3
                ? "Excellent work! Keep it up!"
                : "Good try! Practice makes you better!"
        );

        message.setBounds(100, 395, 800, 45);
        message.setFont(new Font("Arial", Font.PLAIN, 23));
        message.setForeground(new Color(0, 229, 255));
        message.setHorizontalAlignment(JLabel.CENTER);

        // PLAY AGAIN
        JButton replay = new JButton("PLAY AGAIN");
        replay.setBounds(300, 490, 180, 60);
        replay.setFont(new Font("Arial", Font.BOLD, 18));
        replay.setForeground(Color.WHITE);
        replay.setBackground(new Color(79, 70, 229));
        replay.setFocusPainted(false);

        replay.addActionListener(e -> {
            new Level1Frame().setVisible(true);
            dispose();
        });

        // EXIT
        JButton exit = new JButton("NEXT LEVEL >>");
        exit.setBounds(520, 490, 180, 60);
        exit.setFont(new Font("Arial", Font.BOLD, 18));
        exit.setForeground(Color.WHITE);
        exit.setBackground(new Color(168, 85, 255));
        exit.setFocusPainted(false);

      exit.addActionListener(e -> {

    Level1Progress.level2Unlocked = true;
    Level1Progress.level1Stars = Math.min(3, score);

    Openingpage levels = new Openingpage();
    levels.setVisible(true);

    dispose();
});

        panel.add(title);
        panel.add(subtitle);
        
        panel.add(scoreLabel);
        panel.add(message);
        panel.add(replay);
        panel.add(exit);

        add(panel);
    }
 
 // CUSTOM STAR DESIGN
class StarRatingPanel extends JPanel {

    private int score;

    public StarRatingPanel(int score) {
        this.score = Math.max(0, Math.min(score, 5));
        setOpaque(false);
    }

    @Override
    protected void paintComponent(java.awt.Graphics g) {

        super.paintComponent(g);

        java.awt.Graphics2D g2 =
            (java.awt.Graphics2D) g.create();

        g2.setRenderingHint(
            java.awt.RenderingHints.KEY_ANTIALIASING,
            java.awt.RenderingHints.VALUE_ANTIALIAS_ON
        );

        for (int i = 0; i < 5; i++) {

            java.awt.Polygon star = new java.awt.Polygon();

            int centerX = 40 + (i * 80);
            int centerY = 48;

            for (int j = 0; j < 10; j++) {

                double angle = -Math.PI / 2 + j * Math.PI / 5;

                int radius = (j % 2 == 0) ? 35 : 15;

                int x = centerX +
                    (int)(radius * Math.cos(angle));

                int y = centerY +
                    (int)(radius * Math.sin(angle));

                star.addPoint(x, y);
            }

            if (i < score) {
                // GOLDEN FILLED STAR
                g2.setColor(new Color(255, 195, 40));
                g2.fillPolygon(star);
            } else {
                // EMPTY STAR
                g2.setColor(new Color(7, 21, 46));
                g2.fillPolygon(star);
            }

            // NEON OUTLINE
            g2.setColor(new Color(190, 80, 255));
            g2.setStroke(new java.awt.BasicStroke(3));
            g2.drawPolygon(star);
        }

        g2.dispose();
    }
}

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new CompletionFrame(5).setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
