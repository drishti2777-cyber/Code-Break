package codebreak.ui;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author arjun
 */
import javax.swing.*;
import java.awt.*;
public class dashb1 extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(dashb1.class.getName());

    /**
     * Creates new form dashb1
     */
   


 

public dashb1() {

    initComponents();

    try {

        java.net.URL url = getClass().getResource(
            "/codebreak/ui/"
        );

        if (url == null) {
            System.out.println("IMAGE NOT FOUND!");
            return;
        }

        java.awt.image.BufferedImage img =
            javax.imageio.ImageIO.read(url);

        // BACKGROUND PANEL
        JPanel backgroundPanel = new JPanel() {

            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.drawImage(
                    img,
                    0, 0,
                    getWidth(),
                    getHeight(),
                    this
                );
            }
        };

        backgroundPanel.setLayout(null);

        // LOGIN BUTTON
        JButton loginButton = new JButton("LOGIN");

        // SIGN UP BUTTON
        JButton signupButton = new JButton("SIGN UP");

        // BUTTON STYLING
        JButton[] buttons = {loginButton, signupButton};

        for (JButton button : buttons) {

            button.setFont(
                new Font("Arial", Font.BOLD, 25)
            );

            button.setOpaque(false);
            button.setContentAreaFilled(false);
            button.setBorderPainted(false);
            button.setFocusPainted(false);

            button.setCursor(
                new Cursor(Cursor.HAND_CURSOR)
            );
        }

        loginButton.setForeground(
            new Color(0, 230, 255)
        );

        signupButton.setForeground(
            new Color(190, 100, 255)
        );

        // LOGIN HOVER
        loginButton.addMouseListener(
            new java.awt.event.MouseAdapter() {

                public void mouseEntered(
                    java.awt.event.MouseEvent e) {

                    loginButton.setForeground(Color.WHITE);
                }

                public void mouseExited(
                    java.awt.event.MouseEvent e) {

                    loginButton.setForeground(
                        new Color(0, 230, 255)
                    );
                }
            }
        );

        // SIGNUP HOVER
        signupButton.addMouseListener(
            new java.awt.event.MouseAdapter() {

                public void mouseEntered(
                    java.awt.event.MouseEvent e) {

                    signupButton.setForeground(Color.WHITE);
                }

                public void mouseExited(
                    java.awt.event.MouseEvent e) {

                    signupButton.setForeground(
                        new Color(190, 100, 255)
                    );
                }
            }
        );

        // CLICK ACTIONS
        loginButton.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this, "Login page coming soon!"
            )
        );

        signupButton.addActionListener(e ->
            JOptionPane.showMessageDialog(
                this, "Sign Up page coming soon!"
            )
        );

        // ADD BUTTONS
        backgroundPanel.add(loginButton);
        backgroundPanel.add(signupButton);

        // BUTTON POSITIONING
        Runnable positionButtons = () -> {

            int w = backgroundPanel.getWidth();
            int h = backgroundPanel.getHeight();

            int buttonWidth = Math.min(360, (int)(w * 0.23));
            int buttonHeight = 85;
            int gap = 60;

            int totalWidth = (2 * buttonWidth) + gap;
            int startX = (w - totalWidth) / 2;

            int buttonY = (int)(h * 0.745);

            loginButton.setBounds(
                startX, buttonY,
                buttonWidth, buttonHeight
            );

            signupButton.setBounds(
                startX + buttonWidth + gap,
                buttonY,
                buttonWidth, buttonHeight
            );
        };

        // AUTOMATIC RESIZING
        backgroundPanel.addComponentListener(
            new java.awt.event.ComponentAdapter() {

                @Override
                public void componentResized(
                    java.awt.event.ComponentEvent e) {

                    positionButtons.run();
                }
            }
        );

        setContentPane(backgroundPanel);

        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);

        System.out.println("CODEBREAK READY!");

    } catch (Exception e) {
        e.printStackTrace();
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

    try {
        for (javax.swing.UIManager.LookAndFeelInfo info :
                javax.swing.UIManager.getInstalledLookAndFeels()) {

            if ("Nimbus".equals(info.getName())) {
                javax.swing.UIManager.setLookAndFeel(
                    info.getClassName()
                );
                break;
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

        
        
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
        java.awt.EventQueue.invokeLater(() -> new dashb1().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
