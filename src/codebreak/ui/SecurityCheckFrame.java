/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */

package codebreak.ui;


import javax.swing.SwingConstants;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.border.LineBorder;
import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.Rectangle;
import java.awt.Image;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.util.IdentityHashMap;
import java.util.Map;
import javax.swing.ImageIcon;


public class SecurityCheckFrame extends JFrame {
    
    private final Map<Component, Rectangle> originalBounds =
        new IdentityHashMap<>();

private final Map<Component, Font> originalFonts =
        new IdentityHashMap<>();

private final int DESIGN_WIDTH = 2377;
private final int DESIGN_HEIGHT = 1020;

    private int[] selectedAnswers = {-1, -1};
    private int[] questionIndexes = new int[2];
    private int[] lastQuestionIndexes = {-1, -1};
    private boolean answersSubmitted = false;
   
private boolean[] answered = {false, false};

private JButton[] optionButtons = new JButton[8];
private JLabel feedbackLabel;
private final Color WRONG_RED = new Color(255, 60, 60);
private final Color CORRECT_GREEN = new Color(0, 255, 100);

    private final String[] questions = {
        "Which protocol is used to securely browse websites?",
        "What is the main purpose of a firewall?",
        "Which of these is a strong password?",
        "What does phishing attempt to steal?",
        "Which protocol encrypts data during transmission?",
        "What should you do with an unknown email attachment?"
    };

    private final String[][] options = {
        {"HTTP", "HTTPS", "FTP", "SMTP"},
        {"Increase speed", "Block unauthorized access", "Store files", "Create passwords"},
        {"12345678", "password", "Dri@2026#Secure", "abcdef"},
        {"Personal information", "Screen brightness", "Internet speed", "Battery power"},
        {"HTTPS", "HTTP", "FTP", "Telnet"},
        {"Open it immediately", "Forward it", "Verify the sender first", "Download everything"}
    };

    private final int[] correctAnswers = {1, 1, 2, 0, 0, 2};

    private final Color CYAN = new Color(0, 220, 255);
    private final Color PURPLE = new Color(180, 80, 255);

   public SecurityCheckFrame() {

    initComponents();

    setTitle("CodeBreak - Security Check");
    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
    setExtendedState(JFrame.MAXIMIZED_BOTH);

    // Allow manual component resizing
    jPanel1.setLayout(null);

    optionButtons[0] = jButton1;
    optionButtons[1] = jButton2;
    optionButtons[2] = jButton3;
    optionButtons[3] = jButton4;
    optionButtons[4] = jButton5;
    optionButtons[5] = jButton6;
    optionButtons[6] = jButton7;
    optionButtons[7] = jButton8;

    for (JButton btn : optionButtons) {
        btn.setFocusPainted(false);
        btn.setFocusable(false);
    }

    setupSecurityCheck();
    loadQuestions();
    makeResponsive();
}
   
   
   
   
   
    private void setupSecurityCheck() {

    jLabel2.setForeground(Color.WHITE);
    jLabel3.setForeground(Color.WHITE);

jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 23));
jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 23));

jLabel2.setHorizontalAlignment(SwingConstants.CENTER);
jLabel2.setVerticalAlignment(SwingConstants.CENTER);

jLabel3.setHorizontalAlignment(SwingConstants.CENTER);
jLabel3.setVerticalAlignment(SwingConstants.CENTER);

jLabel2.setForeground(Color.WHITE);
jLabel3.setForeground(Color.WHITE);

jLabel2.setHorizontalAlignment(SwingConstants.CENTER);
jLabel3.setHorizontalAlignment(SwingConstants.CENTER);

jLabel2.setVerticalAlignment(SwingConstants.CENTER);
jLabel3.setVerticalAlignment(SwingConstants.CENTER);



    jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
    jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    JButton[] buttons = {
        jButton1, jButton2, jButton3, jButton4,
        jButton5, jButton6, jButton7, jButton8
    };
    
    
    for (JButton btn : optionButtons) {
    btn.setHorizontalAlignment(SwingConstants.CENTER);
    btn.setVerticalAlignment(SwingConstants.CENTER);
    btn.setFont(new Font("Segoe UI", Font.BOLD, 23));
}

for (JButton button : buttons) {

    button.setHorizontalAlignment(SwingConstants.CENTER);
    button.setVerticalAlignment(SwingConstants.CENTER);

    button.setOpaque(false);
    button.setContentAreaFilled(false);
    button.setBorderPainted(false);
    button.setFocusPainted(false);

    button.setForeground(Color.WHITE);

    button.setFont(new Font("Segoe UI", Font.BOLD, 23));

    button.setCursor(
        new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
    );
}


for (int i = 0; i < buttons.length; i++) {

    final int index = i;

    buttons[i].addActionListener(e -> selectOption(index));
}

jButton9.setText("SUBMIT");
jButton9.setForeground(Color.WHITE);
jButton9.setFont(new Font("Segoe UI", Font.BOLD, 23));
jButton9.setEnabled(true);
jButton9.setCursor(
    new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR)
);

jButton9.addActionListener(e -> handleSubmitOrRetry());
    }
    
  private void handleSubmitOrRetry() {

    if (jButton9.getText().equals("RETRY")) {
        loadQuestions();
        return;
    }

    checkAnswers();
}
    
    
    
 private void checkAnswers() {

    if (selectedAnswers[0] == -1 || selectedAnswers[1] == -1) {
        JOptionPane.showMessageDialog(
            this, "Please answer both questions first!"
        );
        return;
    }

    boolean firstCorrect =
        selectedAnswers[0] == correctAnswers[questionIndexes[0]];

    boolean secondCorrect =
        selectedAnswers[1] == correctAnswers[questionIndexes[1]];

    if (firstCorrect && secondCorrect) {

        answersSubmitted = true;

        JOptionPane.showMessageDialog(
            this,
            "Excellent! Both answers are correct.\nLevel 1 Unlocked!"
        );

        new Level1Frame().setVisible(true);
        dispose();

    } else {
        jButton9.setText("RETRY");
    }
}
    
    

    private void loadQuestions() {

        jButton9.setEnabled(true);
jButton9.setForeground(Color.WHITE);
jButton9.setFont(new Font("Segoe UI", Font.BOLD, 23));
jButton9.setText("SUBMIT");
        Random random = new Random();

       int newQ1, newQ2;

do {
    newQ1 = random.nextInt(questions.length);
    newQ2 = random.nextInt(questions.length);

} while (
    newQ1 == newQ2 ||
    (newQ1 == lastQuestionIndexes[0] &&
     newQ2 == lastQuestionIndexes[1]) ||
    (newQ1 == lastQuestionIndexes[1] &&
     newQ2 == lastQuestionIndexes[0])
);

questionIndexes[0] = newQ1;
questionIndexes[1] = newQ2;

lastQuestionIndexes[0] = newQ1;
lastQuestionIndexes[1] = newQ2;

        selectedAnswers[0] = -1;
selectedAnswers[1] = -1;

answered[0] = false;
answered[1] = false;

answersSubmitted = false;

        jLabel2.setText("Q1. " + questions[questionIndexes[0]]);
        jLabel3.setText("Q2. " + questions[questionIndexes[1]]);

        JButton[] buttons = {
            jButton1, jButton2, jButton3, jButton4,
            jButton5, jButton6, jButton7, jButton8
        };

        for (int i = 0; i < 8; i++) {

            int questionNumber = i / 4;
            int optionNumber = i % 4;

            buttons[i].setText(
                (char) ('A' + optionNumber) + ". " +
                options[questionIndexes[questionNumber]][optionNumber]
            );

            buttons[i].setForeground(Color.WHITE);
            buttons[i].setBorderPainted(false);
            buttons[i].setContentAreaFilled(false);
            buttons[i].setEnabled(true);
        }
    }

    
    
private Image originalBackgroundImage;

private void makeResponsive() {

    // Store original positions and fonts
    for (Component c : jPanel1.getComponents()) {

        originalBounds.put(c, c.getBounds());
        originalFonts.put(c, c.getFont());
    }

    originalBackgroundImage =
        ((ImageIcon) jLabel1.getIcon()).getImage();

    jPanel1.addComponentListener(new ComponentAdapter() {

        @Override
        public void componentResized(ComponentEvent e) {
            resizePage();
        }
    });

    // Apply resizing when the window first opens
    SwingUtilities.invokeLater(this::resizePage);
}




private void resizePage() {

    int panelWidth = jPanel1.getWidth();
    int panelHeight = jPanel1.getHeight();

    if (panelWidth <= 0 || panelHeight <= 0) {
        return;
    }

    double scaleX = (double) panelWidth / DESIGN_WIDTH;
    double scaleY = (double) panelHeight / DESIGN_HEIGHT;

    // Maintain original proportions
    double scale = Math.min(scaleX, scaleY);

    int scaledWidth = (int) (DESIGN_WIDTH * scale);
    int scaledHeight = (int) (DESIGN_HEIGHT * scale);

    int offsetX = (panelWidth - scaledWidth) / 2;
    int offsetY = (panelHeight - scaledHeight) / 2;

    for (Component c : jPanel1.getComponents()) {

        if (c == jLabel1) {
            continue;
        }

        Rectangle r = originalBounds.get(c);

        if (r == null) {
            continue;
        }

        c.setBounds(
            offsetX + (int)(r.x * scale),
            offsetY + (int)(r.y * scale),
            (int)(r.width * scale),
            (int)(r.height * scale)
        );

Font f = originalFonts.get(c);

if (f != null) {

    if (c == jLabel2 || c == jLabel3) {
        c.setFont(new Font("Segoe UI", Font.BOLD, 23));
    }

    else if (c instanceof JButton && c != jButton9) {
        c.setFont(new Font("Segoe UI", Font.BOLD, 23));
    }

    else if (c == jButton9) {
        c.setFont(new Font("Segoe UI", Font.BOLD, 23));
    }

    else {
        c.setFont(f.deriveFont(
            Math.max(9f, (float)(f.getSize() * scale))
        ));
    }
}
    }
    
    
    
// Option button layout
int buttonWidth = (int)(panelWidth * 0.31);
int buttonHeight = (int)(panelHeight * 0.065);

int leftX = (int)(panelWidth * 0.18);
int rightX = (int)(panelWidth * 0.52);

int q1Y1 = (int)(panelHeight * 0.43);
int q1Y2 = (int)(panelHeight * 0.50);

int q2Y1 = (int)(panelHeight * 0.76);
int q2Y2 = (int)(panelHeight * 0.83);

// Question 1
optionButtons[0].setBounds(leftX, q1Y1, buttonWidth, buttonHeight);
optionButtons[1].setBounds(rightX, q1Y1, buttonWidth, buttonHeight);
optionButtons[2].setBounds(leftX, q1Y2, buttonWidth, buttonHeight);
optionButtons[3].setBounds(rightX, q1Y2, buttonWidth, buttonHeight);

// Question 2
optionButtons[4].setBounds(leftX, q2Y1, buttonWidth, buttonHeight);
optionButtons[5].setBounds(rightX, q2Y1, buttonWidth, buttonHeight);
optionButtons[6].setBounds(leftX, q2Y2, buttonWidth, buttonHeight);
optionButtons[7].setBounds(rightX, q2Y2, buttonWidth, buttonHeight);

// QUESTION TEXT POSITIONING

// Question 1
jLabel2.setBounds(
    (int)(panelWidth * 0.17),
    (int)(panelHeight * 0.285),
    (int)(panelWidth * 0.66),
    (int)(panelHeight * 0.12)
);

// Question 2
jLabel3.setBounds(
    (int)(panelWidth * 0.17),
    (int)(panelHeight * 0.61),
    (int)(panelWidth * 0.66),
    (int)(panelHeight * 0.12)
);

// Horizontal and vertical centering
jLabel2.setHorizontalAlignment(SwingConstants.CENTER);
jLabel2.setVerticalAlignment(SwingConstants.CENTER);

jLabel3.setHorizontalAlignment(SwingConstants.CENTER);
jLabel3.setVerticalAlignment(SwingConstants.CENTER);


    
// Submit button positioning
jButton9.setBounds(
    (int)(panelWidth * 0.76),
    (int)(panelHeight * 0.90),
    (int)(panelWidth * 0.22),
    (int)(panelHeight * 0.075)
);


jLabel1.setBounds(0, 0, panelWidth, panelHeight);

Image scaledImage = originalBackgroundImage.getScaledInstance(
    panelWidth, panelHeight, Image.SCALE_SMOOTH);

jLabel1.setIcon(new ImageIcon(scaledImage));

    jPanel1.revalidate();
    jPanel1.repaint();
}

private void selectOption(int index) {

    int questionNumber = index / 4;
    int optionNumber = index % 4;

    if (answered[questionNumber] || answersSubmitted) {
        return;
    }

    selectedAnswers[questionNumber] = optionNumber;

    int correctOption = correctAnswers[questionIndexes[questionNumber]];
    int correctIndex = questionNumber * 4 + correctOption;

    optionButtons[correctIndex].setForeground(CORRECT_GREEN);

    if (optionNumber == correctOption) {
        optionButtons[index].setForeground(CORRECT_GREEN);
    } else {
        optionButtons[index].setForeground(WRONG_RED);
    }

    answered[questionNumber] = true;

    updateSubmitButton();
}



private void updateSubmitButton() {

    jButton9.setEnabled(true);
    jButton9.setForeground(Color.WHITE);
    jButton9.setFont(new Font("Segoe UI", Font.BOLD, 23));

    if (!answered[0] || !answered[1]) {
        jButton9.setText("SUBMIT");
        return;
    }

    boolean firstCorrect =
        selectedAnswers[0] == correctAnswers[questionIndexes[0]];

    boolean secondCorrect =
        selectedAnswers[1] == correctAnswers[questionIndexes[1]];

    if (firstCorrect && secondCorrect) {
        jButton9.setText("SUBMIT");
    } else {
        jButton9.setText("RETRY");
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

        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(6, 20, 43));
        jPanel1.setForeground(new java.awt.Color(6, 20, 43));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 346, 1030, 60));
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 656, 1030, 60));

        jButton1.setBorderPainted(false);
        jButton1.setContentAreaFilled(false);
        jButton1.setFocusPainted(false);
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 443, 480, 40));

        jButton2.setBorderPainted(false);
        jButton2.setContentAreaFilled(false);
        jButton2.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jButton2.setFocusPainted(false);
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 510, 480, 40));

        jButton3.setBorderPainted(false);
        jButton3.setContentAreaFilled(false);
        jButton3.setFocusPainted(false);
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 443, 470, 40));

        jButton4.setBorderPainted(false);
        jButton4.setContentAreaFilled(false);
        jButton4.setFocusPainted(false);
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(925, 513, 470, 40));

        jButton5.setBorderPainted(false);
        jButton5.setContentAreaFilled(false);
        jButton5.setFocusPainted(false);
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 753, 480, 40));

        jButton6.setBorderPainted(false);
        jButton6.setContentAreaFilled(false);
        jButton6.setFocusPainted(false);
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 823, 480, 40));

        jButton7.setBorderPainted(false);
        jButton7.setContentAreaFilled(false);
        jButton7.setFocusPainted(false);
        jButton7.addActionListener(this::jButton7ActionPerformed);
        jPanel1.add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 753, 480, 40));

        jButton8.setBorderPainted(false);
        jButton8.setContentAreaFilled(false);
        jButton8.setFocusPainted(false);
        jPanel1.add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 823, 480, 40));

        jButton9.setBorderPainted(false);
        jButton9.setContentAreaFilled(false);
        jButton9.setFocusPainted(false);
        jPanel1.add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(1350, 903, 320, 50));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\drishti\\OneDrive\\Desktop\\Security-level1.png")); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 0, 2377, 1020));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton7ActionPerformed

    /**
     * @param args the command line arguments
     */
public static void main(String args[]) {

    java.awt.EventQueue.invokeLater(() -> {
        new SecurityCheckFrame().setVisible(true);
    });

}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
