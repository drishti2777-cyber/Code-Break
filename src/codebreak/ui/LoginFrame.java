/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package codebreak.ui;

import java.awt.Image;
import javax.swing.JTextField;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import javax.swing.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.security.MessageDigest;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;


/**
 *
 * @author drishti
 */
public class LoginFrame extends javax.swing.JFrame {
    
   private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(LoginFrame.class.getName());
   private Image originalImage;
   private JButton signupButton;


    /**
     * Creates new form LoginFrame
     */
    public LoginFrame() {
        initComponents();
       
       setupLoginUI();
 
    }

    private void setupLoginUI() {
               jPanel1.setLayout(null);

    // Store original background image
    originalImage = ((ImageIcon) jLabel1.getIcon()).getImage();

    // USERNAME
    txtUsername.setText("Game ID");
    // USERNAME FIELD
txtUsername.setOpaque(false);
txtUsername.setBackground(new Color(0, 0, 0, 0));
txtUsername.setBorder(BorderFactory.createEmptyBorder());
txtUsername.setForeground(Color.WHITE);
txtUsername.setCaretColor(Color.CYAN);
txtUsername.setFont(new Font("Segoe UI", Font.PLAIN, 18));
txtUsername.setUI(new javax.swing.plaf.basic.BasicTextFieldUI());

    txtUsername.addFocusListener(new FocusAdapter() {
        @Override
        public void focusGained(FocusEvent e) {
            if (txtUsername.getText().equals("Game ID")) {
                txtUsername.setText("");
                txtUsername.setForeground(Color.CYAN);
            }
        }

        @Override
        public void focusLost(FocusEvent e) {
            if (txtUsername.getText().isEmpty()) {
                txtUsername.setText("Game ID");
                txtUsername.setForeground(Color.CYAN);
            }
        }
    });

    // PASSWORD
    txtPassword.setText("Password");
    txtPassword.setOpaque(false);
txtPassword.setBackground(new Color(0, 0, 0, 0));
txtPassword.setBorder(BorderFactory.createEmptyBorder());
txtPassword.setForeground(Color.WHITE);
txtPassword.setCaretColor(Color.CYAN);
txtPassword.setFont(new Font("Segoe UI", Font.PLAIN, 18));
txtPassword.setUI(new javax.swing.plaf.basic.BasicPasswordFieldUI());


    txtPassword.addFocusListener(new FocusAdapter() {
        @Override
        public void focusGained(FocusEvent e) {
            if (String.valueOf(txtPassword.getPassword()).equals("Password")) {
                txtPassword.setText("");
                txtPassword.setEchoChar('*');
                txtPassword.setForeground(Color.CYAN);
            }
        }

        @Override
        public void focusLost(FocusEvent e) {
            if (txtPassword.getPassword().length == 0) {
                txtPassword.setText("Password");
                txtPassword.setEchoChar((char) 0);
                txtPassword.setForeground(Color.GRAY);
            }
        }
    });

    // LOGIN BUTTON
    jButton1.setText("LOG IN");
    
    jButton1.setFont(new Font("Segoe UI", Font.BOLD, 20));
    
    
// SIGNUP BUTTON
signupButton = new JButton("Not Registered? Sign Up");

signupButton.setFont(
    new Font("Segoe UI", Font.BOLD, 16)
);

signupButton.setForeground(new Color(255, 0, 0));
signupButton.setFont(new Font("Segoe UI", Font.BOLD, 17));
signupButton.setOpaque(false);
signupButton.setContentAreaFilled(false);
signupButton.setBorderPainted(false);
signupButton.setFocusPainted(false);

signupButton.setCursor(
    new Cursor(Cursor.HAND_CURSOR)
);

jPanel1.add(signupButton);
signupButton.addActionListener(e -> {
    new SignupPage_1().setVisible(true);
    this.dispose();
});


    // RESIZE BACKGROUND AND POSITION COMPONENTS
    jPanel1.addComponentListener(new java.awt.event.ComponentAdapter() {
        @Override
        public void componentResized(java.awt.event.ComponentEvent e) {

            int w = jPanel1.getWidth();
            int h = jPanel1.getHeight();

            jLabel1.setBounds(0, 0, w, h);

            Image scaled = originalImage.getScaledInstance(
                w, h, Image.SCALE_SMOOTH
            );

            jLabel1.setIcon(new ImageIcon(scaled));

            
// USERNAME - inside the person icon box
txtUsername.setBounds(
    (int)(w * 0.39),
    (int)(h * 0.43),
    (int)(w * 0.50),
    50
);

// PASSWORD - inside the lock icon box
txtPassword.setBounds(
    (int)(w * 0.39),
    (int)(h * 0.55),
    (int)(w * 0.50),
    50
);

// LOGIN BUTTON
jButton1.setBounds(
    (int)(w * 0.40),
    (int)(h * 0.68),
    (int)(w * 0.20),
    55
);

// SIGNUP BUTTON POSITION
signupButton.setBounds(
    (int)(w * 0.35),
    (int)(h * 0.76),
    (int)(w * 0.30),
    40
);

            jPanel1.setComponentZOrder(
                jLabel1, jPanel1.getComponentCount() - 1
            );
        }
    });

    setExtendedState(JFrame.MAXIMIZED_BOTH);

}
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txtUsername = new javax.swing.JTextField();
        txtPassword = new javax.swing.JPasswordField();
        jButton1 =  new NeonButton("LOG IN");
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("CodeBreak - Login");
        setBackground(new java.awt.Color(7, 21, 34));
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(7, 21, 34));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(txtUsername, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 600, 500, 40));
        jPanel1.add(txtPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(760, 712, 500, 40));

        jButton1.setText("Login");
        jButton1.addActionListener(this::jButton1ActionPerformed);
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 830, 140, 60));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\drishti\\OneDrive\\Desktop\\login page 1.png")); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 10, 1310, 1300));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        String username = txtUsername.getText().trim();
    char[] password = txtPassword.getPassword();

    // Empty field validation
    if (username.isEmpty() || username.equals("Game ID")
            || password.length == 0
            || new String(password).equals("Password")) {

        JOptionPane.showMessageDialog(
            this,
            "Please enter your Game ID and Password!"
        );

        java.util.Arrays.fill(password, '\0');
        return;
    }

    String sql = "SELECT password_hash FROM users WHERE username = ?";

    try {

        Connection con = DBConnection.getConnection();

        if (con == null) {
            JOptionPane.showMessageDialog(
                this,
                "Database connection failed!"
            );
            return;
        }

        try (con;
             PreparedStatement pst = con.prepareStatement(sql)) {

            pst.setString(1, username);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {

                    String storedHash = rs.getString("password_hash");

                    boolean passwordCorrect =
                        verifyPassword(password, storedHash);

                 if (passwordCorrect) {

    JOptionPane.showMessageDialog(
            this,
            "Login Successful! Welcome " + username
    );

    Level1Progress.currentUsername = username;

    Level1Progress.loadLatestProgress();

    SwingUtilities.invokeLater(() -> {

        try {
            Openingpage opening = new Openingpage();
            opening.setVisible(true);

            this.dispose();

        } catch (Exception ex) {
            ex.printStackTrace();

            JOptionPane.showMessageDialog(
                    null,
                    "Opening Page Error: " + ex.getMessage()
            );
        }
    });

}

                  else {

                        JOptionPane.showMessageDialog(
                            this,
                            "Incorrect Password!"
                        );
                    }

                } else {

                    JOptionPane.showMessageDialog(
                        this,
                        "Account not found! Please Sign Up first."
                    );
                }
            }
        }

    } catch (Exception ex) {

        JOptionPane.showMessageDialog(
            this,
            "Login Error: " + ex.getMessage()
        );

        ex.printStackTrace();

    } finally {
        java.util.Arrays.fill(password, '\0');
    }
    }//GEN-LAST:event_jButton1ActionPerformed
private boolean verifyPassword(
        char[] enteredPassword,
        String storedHash) throws Exception {

    String[] parts = storedHash.split("\\$");

    if (parts.length != 4) {
        return false;
    }

    String algorithm = parts[0];
    int iterations = Integer.parseInt(parts[1]);

    if (!algorithm.equals("PBKDF2WithHmacSHA256")) {
        return false;
    }

    byte[] salt = Base64.getDecoder().decode(parts[2]);
    byte[] originalHash = Base64.getDecoder().decode(parts[3]);

    PBEKeySpec spec = new PBEKeySpec(
        enteredPassword,
        salt,
        iterations,
        256
    );

    try {
        byte[] enteredHash = SecretKeyFactory
            .getInstance(algorithm)
            .generateSecret(spec)
            .getEncoded();

        return MessageDigest.isEqual(
            originalHash,
            enteredHash
        );

    } finally {
        spec.clearPassword();
    }
}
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
        java.awt.EventQueue.invokeLater(() -> new LoginFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField txtPassword;
    private javax.swing.JTextField txtUsername;
    // End of variables declaration//GEN-END:variables
}
