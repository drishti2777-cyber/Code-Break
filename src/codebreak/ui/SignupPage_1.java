/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

/**
 *
 * @author arjun
 */

package codebreak.ui;
import codebreak.ui.LoginFrame;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.net.URL;
import javax.imageio.ImageIO;

public class SignupPage_1 extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SignupPage_1.class.getName());

    /**
     * Creates new form SignupPage
     */
    public SignupPage_1() {
        initComponents();try {

    URL url = getClass().getResource(
        "/codebreak/ui/signup_bg.png.jpeg"
    );

    if (url == null) {
        System.out.println("Background image not found!");
        return;
    }

    BufferedImage img = ImageIO.read(url);

    JPanel background = new JPanel() {

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            g.drawImage(
                img,
                0,
                0,
                getWidth(),
                getHeight(),
                this
            );
        }
    };

    setContentPane(background);
    
// Set layout for adding components
background.setLayout(null);

// CREATE ACCOUNT HEADING
JLabel heading = new JLabel(
    "CREATE YOUR ACCOUNT",
    SwingConstants.CENTER
);

heading.setFont(
    new Font("Arial", Font.BOLD, 25)
);

heading.setForeground(
    new Color(0, 230, 255)
);

// Position heading inside the neon panel
heading.setBounds(950, 185, 500, 55);
heading.setHorizontalAlignment(SwingConstants.CENTER);


// Add heading to background
background.add(heading);

// USERNAME LABEL
JLabel usernameLabel = new JLabel("USERNAME");

usernameLabel.setFont(
    new Font("Arial", Font.BOLD, 16)
);

usernameLabel.setForeground(
    new Color(0, 230, 255)
);

usernameLabel.setBounds(970, 245, 450, 30);

background.add(usernameLabel);


// USERNAME INPUT FIELD
JTextField usernameField = new JTextField();

usernameField.setFont(
    new Font("Arial", Font.PLAIN, 17)
);

usernameField.setForeground(Color.WHITE);

usernameField.setBackground(
    new Color(10, 22, 48)
);

usernameField.setCaretColor(Color.WHITE);

usernameField.setBorder(
    BorderFactory.createLineBorder(
        new Color(0, 220, 255), 2
    )
);

usernameField.setBounds(970, 275, 440, 45);

background.add(usernameField);

// ================= EMAIL ADDRESS =================

JLabel emailLabel = new JLabel("EMAIL ADDRESS");

emailLabel.setFont(new Font("Arial", Font.BOLD, 16));
emailLabel.setForeground(new Color(0, 230, 255));
emailLabel.setBounds(970, 325, 450, 30);

background.add(emailLabel);

JTextField emailField = new JTextField();

emailField.setFont(new Font("Arial", Font.PLAIN, 17));
emailField.setForeground(Color.WHITE);
emailField.setBackground(new Color(10, 22, 48));
emailField.setCaretColor(Color.WHITE);
emailField.setBorder(
    BorderFactory.createLineBorder(new Color(0, 220, 255), 2)
);
emailField.setBounds(970, 355, 440, 45);

background.add(emailField);


// ================= PASSWORD =================

JLabel passwordLabel = new JLabel("PASSWORD");

passwordLabel.setFont(new Font("Arial", Font.BOLD, 16));
passwordLabel.setForeground(new Color(0, 230, 255));
passwordLabel.setBounds(970, 405, 450, 30);

background.add(passwordLabel);

JPasswordField passwordField = new JPasswordField();

passwordField.setFont(new Font("Arial", Font.PLAIN, 17));
passwordField.setForeground(Color.WHITE);
passwordField.setBackground(new Color(10, 22, 48));
passwordField.setCaretColor(Color.WHITE);
passwordField.setBorder(
    BorderFactory.createLineBorder(new Color(150, 70, 255), 2)
);
passwordField.setBounds(970, 435, 440, 45);

background.add(passwordField);


// ================= CONFIRM PASSWORD =================

JLabel confirmLabel = new JLabel("CONFIRM PASSWORD");

confirmLabel.setFont(new Font("Arial", Font.BOLD, 16));
confirmLabel.setForeground(new Color(0, 230, 255));
confirmLabel.setBounds(970, 485, 450, 30);

background.add(confirmLabel);

JPasswordField confirmPasswordField = new JPasswordField();

confirmPasswordField.setFont(new Font("Arial", Font.PLAIN, 17));
confirmPasswordField.setForeground(Color.WHITE);
confirmPasswordField.setBackground(new Color(10, 22, 48));
confirmPasswordField.setCaretColor(Color.WHITE);
confirmPasswordField.setBorder(
    BorderFactory.createLineBorder(new Color(150, 70, 255), 2)
);
confirmPasswordField.setBounds(970, 515, 440, 45);

background.add(confirmPasswordField);


// ================= SHOW PASSWORD =================

JCheckBox showPassword = new JCheckBox("Show Password");

showPassword.setFont(new Font("Arial", Font.PLAIN, 14));
showPassword.setForeground(Color.WHITE);
showPassword.setOpaque(false);
showPassword.setFocusPainted(false);
showPassword.setBounds(970, 570, 200, 30);

char passwordEcho = passwordField.getEchoChar();

showPassword.addActionListener(e -> {

    if (showPassword.isSelected()) {
        passwordField.setEchoChar((char) 0);
        confirmPasswordField.setEchoChar((char) 0);
    } else {
        passwordField.setEchoChar(passwordEcho);
        confirmPasswordField.setEchoChar(passwordEcho);
    }

});

background.add(showPassword);


// ================= CREATE ACCOUNT BUTTON =================

JButton createButton = new JButton("CREATE ACCOUNT");

createButton.setFont(new Font("Arial", Font.BOLD, 19));
createButton.setForeground(Color.BLACK);
createButton.setBackground(new Color(0, 220, 245));
createButton.setBounds(970, 615, 440, 55);

createButton.setFocusPainted(false);
createButton.setBorder(
    BorderFactory.createLineBorder(new Color(0, 220, 255), 2)
);

createButton.setCursor(new Cursor(Cursor.HAND_CURSOR));

createButton.addMouseListener(
    new java.awt.event.MouseAdapter() {

        public void mouseEntered(java.awt.event.MouseEvent e) {
            createButton.setBackground(new Color(150, 70, 255));
            createButton.setForeground(Color.WHITE);
        }

        public void mouseExited(java.awt.event.MouseEvent e) {
            createButton.setBackground(new Color(0, 220, 245));
            createButton.setForeground(Color.BLACK);
        }
    }
);

createButton.addActionListener(e -> {

    String username = usernameField.getText().trim();
    String email = emailField.getText().trim();

    char[] password = passwordField.getPassword();
    char[] confirmPassword = confirmPasswordField.getPassword();

    if (username.isEmpty() || email.isEmpty()
            || password.length == 0 || confirmPassword.length == 0) {

        JOptionPane.showMessageDialog(this, "Please fill all fields!");
        return;
    }

    if (!email.contains("@") || !email.contains(".")) {
        JOptionPane.showMessageDialog(this, "Enter a valid email!");
        return;
    }

    if (!java.util.Arrays.equals(password, confirmPassword)) {
        JOptionPane.showMessageDialog(this, "Passwords do not match!");
        return;
    }

    try {
        String passwordHash = hashPassword(password);

        String sql = "INSERT INTO users (username, email, password_hash) VALUES (?, ?, ?)";

        try (java.sql.Connection con = DBConnection.getConnection()) {

            if (con == null) {
                JOptionPane.showMessageDialog(this, "Database connection failed!");
                return;
            }

            try (java.sql.PreparedStatement pst = con.prepareStatement(sql)) {

                pst.setString(1, username);
                pst.setString(2, email);
                pst.setString(3, passwordHash);

                pst.executeUpdate();

                JOptionPane.showMessageDialog(
                    this,
                    "Account created successfully!"
                );

               new LoginFrame().setVisible(true);
dispose();
            }
        }

    } catch (java.sql.SQLException ex) {

        if (ex.getErrorCode() == 1062) {
            JOptionPane.showMessageDialog(this, "Username or email already exists!");
        } else {
            JOptionPane.showMessageDialog(this, "Registration failed: " + ex.getMessage());
            ex.printStackTrace();
        }

    } catch (Exception ex) {
        JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        ex.printStackTrace();
    }
});
background.add(createButton);


// ================= LOGIN LINK =================

JLabel loginLabel = new JLabel(
    "Already have an account? LOGIN",
    SwingConstants.CENTER
);

loginLabel.setCursor(
    new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
);

loginLabel.addMouseListener(new java.awt.event.MouseAdapter() {
    @Override
    public void mouseClicked(java.awt.event.MouseEvent e) {
        new LoginFrame().setVisible(true);
        dispose();
    }
});

loginLabel.setFont(new Font("Arial", Font.PLAIN, 15));
loginLabel.setForeground(new Color(190, 180, 255));
loginLabel.setBounds(970, 680, 440, 35);

loginLabel.setCursor(new Cursor(Cursor.HAND_CURSOR));

loginLabel.addMouseListener(
    new java.awt.event.MouseAdapter() {

        public void mouseEntered(java.awt.event.MouseEvent e) {
            loginLabel.setForeground(new Color(0, 230, 255));
        }

        public void mouseExited(java.awt.event.MouseEvent e) {
            loginLabel.setForeground(new Color(190, 180, 255));
        }

//        public void mouseClicked(java.awt.event.MouseEvent e) {
//            JOptionPane.showMessageDialog(
//                SignupPage_1.this,
//                "Login page will be connected soon!"
//            );
//        }
    }
);

background.add(loginLabel);




    setSize(1650, 950);
    setLocationRelativeTo(null);
    setExtendedState(JFrame.MAXIMIZED_BOTH);

    System.out.println("SIGNUP BACKGROUND LOADED!");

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
    
    
    private String hashPassword(char[] password) throws Exception {

    byte[] salt = new byte[16];

    new java.security.SecureRandom().nextBytes(salt);

    javax.crypto.spec.PBEKeySpec spec =
        new javax.crypto.spec.PBEKeySpec(password, salt, 65536, 256);

    byte[] hash = javax.crypto.SecretKeyFactory
        .getInstance("PBKDF2WithHmacSHA256")
        .generateSecret(spec)
        .getEncoded();

    spec.clearPassword();

    
    
    
    return "PBKDF2WithHmacSHA256$65536$"
        + java.util.Base64.getEncoder().encodeToString(salt)
        + "$"
        + java.util.Base64.getEncoder().encodeToString(hash);
}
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
        java.awt.EventQueue.invokeLater(() -> new SignupPage_1().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
