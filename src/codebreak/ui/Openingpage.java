/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package codebreak.ui;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import javax.swing.*;

public class Openingpage extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(Openingpage.class.getName());

    public Openingpage() {

        initComponents();

        getContentPane().removeAll();
        getContentPane().setLayout(new java.awt.BorderLayout());
        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        setTitle("CODEBREAK");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        SwingUtilities.invokeLater(() -> {

            try {

                java.awt.image.BufferedImage original =
                        javax.imageio.ImageIO.read(
                                new java.io.File(
                                        "C:/Users/drishti/OneDrive/Desktop/level1.jpeg"
                                )
                        );

                if (original == null) {
                    throw new Exception("Background image not found!");
                }

                int w = jPanel1.getWidth();
                int h = jPanel1.getHeight();

                if (w <= 0 || h <= 0) {
                    throw new Exception("Panel size is invalid!");
                }

                double scale = Math.max(
                        (double) w / original.getWidth(),
                        (double) h / original.getHeight()
                );

                int newW = (int) (original.getWidth() * scale);
                int newH = (int) (original.getHeight() * scale);

                java.awt.image.BufferedImage fullImage =
                        new java.awt.image.BufferedImage(
                                w, h,
                                java.awt.image.BufferedImage.TYPE_INT_RGB
                        );

                Graphics2D g = fullImage.createGraphics();

                g.setColor(new Color(5, 8, 25));
                g.fillRect(0, 0, w, h);

                int x = (w - newW) / 2;
                int y = (h - newH) / 2;

                g.drawImage(original, x, y, newW, newH, null);
                g.dispose();

                jPanel1.removeAll();
                jPanel1.setLayout(null);

                // Background
                JLabel background = new JLabel(new ImageIcon(fullImage));
                background.setBounds(0, 0, w, h);
                jPanel1.add(background);

                // Level names
                String[] names = {
                    "LEVEL 1",
                    "LEVEL 2",
                    "LEVEL 3"
                };

                // Hover colours
                Color[] colors = {
                    new Color(0, 220, 255),
                    new Color(0, 255, 150),
                    new Color(255, 0, 220)
                };

                double[] centers = {
                    0.260, 0.500, 0.750
                };

                int labelW = 130;
                int labelH = 30;
                int labelY = (int) (h * 0.370);

                // Create level labels
                for (int i = 0; i < names.length; i++) {

                    final int index = i;

                    JLabel levelLabel = new JLabel(
                            names[i],
                            SwingConstants.CENTER
                    );

                    int labelX =
                            (int) (w * centers[i]) - labelW / 2;

                    levelLabel.setBounds(
                            labelX, labelY, labelW, labelH
                    );

                    levelLabel.setForeground(Color.WHITE);
                    levelLabel.setFont(
                            new Font("Arial", Font.BOLD, 20)
                    );

                    levelLabel.setOpaque(false);
                    levelLabel.setBorder(null);

                    levelLabel.setCursor(
                            new java.awt.Cursor(
                                    java.awt.Cursor.HAND_CURSOR
                            )
                    );

                    levelLabel.addMouseListener(
                            new java.awt.event.MouseAdapter() {

                        @Override
                        public void mouseEntered(
                                java.awt.event.MouseEvent e) {

                            levelLabel.setForeground(colors[index]);
                        }

                        @Override
                        public void mouseExited(
                                java.awt.event.MouseEvent e) {

                            levelLabel.setForeground(Color.WHITE);
                        }

                        @Override
                        public void mouseClicked(
                                java.awt.event.MouseEvent e) {

                            if (index == 0) {

                                EscapeRoomFrame1 game =
                                        new EscapeRoomFrame1();

                                game.setVisible(true);
                                Openingpage.this.dispose();
                            }
                        }
                    });

                    jPanel1.add(levelLabel);
                }



                // Keep background behind all components
                jPanel1.setComponentZOrder(
                        background,
                        jPanel1.getComponentCount() - 1
                );

                jPanel1.revalidate();
                jPanel1.repaint();

            } catch (Exception e) {

                e.printStackTrace();

                JOptionPane.showMessageDialog(
                        this,
                        "Background image could not be loaded."
                );
            }
        });
    }


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
     

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(10, 15, 35));

        jPanel1.setBackground(new java.awt.Color(8, 13, 32));
        jPanel1.setForeground(new java.awt.Color(8, 13, 32));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("LEVEL  1");
        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.setFocusPainted(false);
        jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                jButton1MouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                jButton1MouseExited(evt);
            }
        });
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 300, 150, 30));

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("LEVEL  2");
        jButton2.setBorderPainted(false);
        jButton2.setContentAreaFilled(false);
        jButton2.setFocusPainted(false);
        jButton2.addActionListener(this::jButton2ActionPerformed);
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(720, 300, 150, 30));

        jButton3.setBackground(new java.awt.Color(51, 51, 51));
        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("LEVEL  3");
        jButton3.setContentAreaFilled(false);
        jButton3.setFocusPainted(false);
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(1110, 300, 150, 30));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\drishti\\OneDrive\\Desktop\\level1.jpeg")); // NOI18N
        jLabel1.setText("jLabel1");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1780, 810));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1785, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 806, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
      
        EscapeRoomFrame1 game = new EscapeRoomFrame1();
        game.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton1MouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseEntered
         jButton1.setOpaque(true);
        jButton1.setContentAreaFilled(true);
        jButton1.setBackground(new Color(0, 45, 90));
        jButton1.setForeground(Color.CYAN);
        jButton1.setBorder(
                BorderFactory.createLineBorder(Color.CYAN, 3)
        );
    }//GEN-LAST:event_jButton1MouseEntered

    private void jButton1MouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jButton1MouseExited
        // TODO add your handling code here:jButton1.setBackground(new Color(10, 15, 35));
jButton1.setBackground(new Color(10, 15, 35));
        jButton1.setForeground(Color.WHITE);
        jButton1.setBorderPainted(false);



    }//GEN-LAST:event_jButton1MouseExited

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
                                           
   Level2Frame game = new Level2Frame();
        game.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_jButton2ActionPerformed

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
         

        java.awt.EventQueue.invokeLater(
                () -> new Openingpage().setVisible(true)
        );
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
