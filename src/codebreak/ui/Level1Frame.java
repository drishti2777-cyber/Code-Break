/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package codebreak.ui;

import java.awt.Color;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

/**
 *
 * @author drishti
 */
public class Level1Frame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Level1Frame.class.getName());
    private Image originalImage;
    // SCORE AND FEEDBACK LABELS
private javax.swing.JLabel lblScore = new javax.swing.JLabel("SCORE: 0 / 5");
private javax.swing.JLabel lblFeedback = new javax.swing.JLabel("");
private int[] correctAnswers = {2, 1};

private int[] selectedAnswers = {-1, -1};

private boolean[] answered = {false, false};

private JLabel[] feedbackLabels = new JLabel[2];
// Store selected answers so score stays correct

    
    // QUIZ DATA
private int currentQuestion = 0;
private int score = 0;


private String[] questions = {
    "Which is the strongest password?",
    "Why should you use different passwords?",
    "What does two-factor authentication provide?",
    "Which message could be a phishing attempt?",
    "What is the purpose of a password manager?"
};

private String[][] options = {
    {"Password123", "R#8mT@92Lp!", "12345678", "abcdef"},
    {"To save time", "To protect accounts separately", "To make login faster", "No reason"},
    {"Extra security", "Faster internet", "More storage", "Free software"},
    {"A message asking for your password through a suspicious link",
     "A message from a trusted contact",
     "A normal school announcement",
     "A saved reminder"},
    {"To store and manage passwords securely",
     "To share passwords publicly",
     "To remove account security",
     "To create usernames only"}
};


    /**
     * Creates new form Level1Frame
     */

private void setupQuiz() {

    // Hide unused labels
    jLabel2.setVisible(false);
    jLabel3.setVisible(false);
    // SCORE LABEL
    
lblScore.setForeground(new Color(0, 229, 255));
lblScore.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 24));
jPanel1.add(lblScore);

// ANSWER FEEDBACK LABEL
lblFeedback.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 20));
jPanel1.add(lblFeedback);

    // Question number
    lblQuestionNo.setOpaque(false);
    lblQuestionNo.setForeground(new Color(245, 183, 255));
    lblQuestionNo.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));
    lblQuestionNo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    // Main question
    lblQuestion.setOpaque(false);
    lblQuestion.setForeground(Color.WHITE);
    lblQuestion.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 28));
    lblQuestion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);

    // Four transparent option buttons
    JButton[] buttons = {jButton1, jButton2, jButton3, jButton4};

    for (JButton button : buttons) {

        button.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));
        button.setOpaque(false);
        button.setContentAreaFilled(false);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setBorder(null);
        button.setForeground(new Color(245, 247, 255));
    }

    // Option selection
    for (int i = 0; i < buttons.length; i++) {
        final int selected = i;
        buttons[i].addActionListener(e -> checkAnswer(selected));
    }

   // NEXT BUTTON
jButton5.setText("NEXT >>");
jButton5.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 21));
jButton5.setForeground(new Color(0, 229, 255));
jButton5.setOpaque(false);
jButton5.setContentAreaFilled(false);
jButton5.setBorderPainted(false);
jButton5.setFocusPainted(false);
jButton5.setBorder(null);
jButton5.addActionListener(e -> nextQuestion());


// PREVIOUS BUTTON - PURPLE BLOCK
jButton6.setText("<< PREVIOUS");
jButton6.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 21));
jButton6.setForeground(Color.CYAN);
jButton6.setOpaque(false);
jButton6.setContentAreaFilled(false);
jButton6.setBorderPainted(false);
jButton6.setBorder(null);
jButton6.setFocusPainted(false);
jButton6.setFocusPainted(false);
jButton6.addActionListener(e -> previousQuestion());
    displayQuestion();
    positionQuizComponents();
}

private void positionQuizComponents() {

    int w = jPanel1.getWidth();
    int h = jPanel1.getHeight();

    // Question number
    lblQuestionNo.setBounds(
        (int)(w * 0.34), (int)(h * 0.19),
        (int)(w * 0.32), 70
    );

    // Main question
    lblQuestion.setBounds(
        (int)(w * 0.24), (int)(h * 0.30),
        (int)(w * 0.54), 110
    );

    // Four answer options
    int x = (int)(w * 0.32);
    int buttonWidth = (int)(w * 0.39);
    int buttonHeight = (int)(h * 0.09);
    int gap = (int)(h * 0.015);

    JButton[] buttons = {jButton1, jButton2, jButton3, jButton4};

    for (int i = 0; i < 4; i++) {
        buttons[i].setBounds(
            x,
            (int)(h * 0.46) + i * (buttonHeight + gap),
            buttonWidth,
            buttonHeight
        );
    }

// SCORE INSIDE TROPHY BLOCK
lblScore.setBounds(
    (int)(w * 0.085),
    (int)(h * 0.88),
    (int)(w * 0.14),
    45
);

// FEEDBACK - BELOW SCORE
lblFeedback.setBounds(
    (int)(w * 0.04),
    (int)(h * 0.27),
    400,
    50
);

// PREVIOUS BUTTON
jButton6.setBounds(
    (int)(w * 0.78),
    (int)(h * 0.84),
    (int)(w * 0.14),
    (int)(h * 0.10)
);

// NEXT / FINISH LEVEL BUTTON
jButton5.setBounds(
    (int)(w * 0.84),
    (int)(h * 0.84),
    (int)(w * 0.18),
    (int)(h * 0.10)
);
jPanel1.revalidate();
jPanel1.repaint();
}


private void displayQuestion() {


    lblQuestionNo.setText("QUESTION " + (currentQuestion + 1) + " / 5");
    lblQuestion.setText(questions[currentQuestion]);

    JButton[] buttons = {
        jButton1, jButton2, jButton3, jButton4
    };

    int correct = correctAnswers[currentQuestion];
    int selected = selectedAnswers[currentQuestion];

    for (int i = 0; i < 4; i++) {

        buttons[i].setText(options[currentQuestion][i]);
        buttons[i].setForeground(new Color(245, 247, 255));
        buttons[i].setEnabled(!answered);

        // Show correct and wrong answers when returning to a question
        if (answered) {
            if (i == correct) {
                buttons[i].setForeground(Color.GREEN);
            } else if (i == selected) {
                buttons[i].setForeground(Color.RED);
            }
        }
    }

    // Show feedback
    if (answered) {

        if (selected == correct) {
            lblFeedback.setText("CORRECT! +1 POINT");
            lblFeedback.setForeground(Color.GREEN);
        } else {
            lblFeedback.setText("WRONG! NO POINT");
            lblFeedback.setForeground(Color.RED);
        }

    } else {
        lblFeedback.setText("");
    }

    updateScore();
    

    // Hide PREVIOUS button on FINISH LEVEL
if (currentQuestion == 4) {
    jButton6.setVisible(false);
} else {
    jButton6.setVisible(true);
    jButton6.setEnabled(currentQuestion > 0);
}

    // Next button is enabled only after answering
    jButton5.setEnabled(answered);

    if (currentQuestion == 4) {
        jButton5.setText("FINISH LEVEL >>");
    } else {
        jButton5.setText("NEXT >>");
    }

}


private void checkAnswer(int index) {

    int questionNumber = index / 4;
    int optionNumber = index % 4;

    if (answered[questionNumber]) {
        return;
    }

    int actualQuestion = questionIndexes[questionNumber];

    int correct = correctAnswers[actualQuestion];

    selectedAnswers[questionNumber] = optionNumber;
    answered[questionNumber] = true;

    JButton[] buttons = {
        jButton1, jButton2, jButton3, jButton4
    };

    if (optionNumber == correct) {

        feedbackLabels[questionNumber].setText("CORRECT!");
        feedbackLabels[questionNumber].setForeground(Color.GREEN);

    } else {

        feedbackLabels[questionNumber].setText("WRONG!");
        feedbackLabels[questionNumber].setForeground(Color.RED);
    }

    buttons[correct].setForeground(Color.GREEN);

    if (optionNumber != correct) {
        buttons[optionNumber].setForeground(Color.RED);
    }

    for (JButton button : buttons) {
        button.setEnabled(false);
    }
}
//Immediately below this method, add:
private void previousQuestion() {

    if (currentQuestion > 0) {

        currentQuestion--;
        displayQuestion();
    }
}

private void resizeBackground() {

  if (originalImage == null) {
        return;
    }

    int w = jPanel1.getWidth();
    int h = jPanel1.getHeight();

    if (w <= 0 || h <= 0) {
        return;
    }

    Image scaled = originalImage.getScaledInstance(
        w, h, Image.SCALE_SMOOTH
    );

    jLabel1.setIcon(new ImageIcon(scaled));
    jLabel1.setBounds(0, 0, w, h);

    jPanel1.setComponentZOrder(
        jLabel1, jPanel1.getComponentCount() - 1
    );

    jPanel1.repaint();
}


    public Level1Frame() {
        
        
       // Initialize NetBeans components
  initComponents();

    // Make the main panel fill the complete window
    getContentPane().setLayout(
        new java.awt.BorderLayout()
    );

    getContentPane().add(
        jPanel1,
        java.awt.BorderLayout.CENTER
    );

    // Set panel layout
    jPanel1.setLayout(null);

    // Maximize window
    setExtendedState(javax.swing.JFrame.MAXIMIZED_BOTH);

    // Check background image
    if (jLabel1.getIcon() == null) {
        JOptionPane.showMessageDialog(
            this,
            "Background image not found!"
        );
        return;
    }

    // Store original background image
    originalImage = ((ImageIcon) jLabel1.getIcon()).getImage();

    // Resize background and quiz components
    jPanel1.addComponentListener(
        new java.awt.event.ComponentAdapter() {

            @Override
            public void componentResized(
                java.awt.event.ComponentEvent e) {

                resizeBackground();
                positionQuizComponents();
            }
        }
    );

    // Initialize quiz
    setupQuiz();

    // Set correct sizes after window opens
    javax.swing.SwingUtilities.invokeLater(() -> {
        resizeBackground();
        positionQuizComponents();
    });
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
        lblQuestionNo = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        lblQuestion = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(7, 21, 46));
        jPanel1.setForeground(new java.awt.Color(7, 21, 46));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 930, 150, 70));
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 526, 710, 80));
        jPanel1.add(lblQuestionNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(757, 450, 360, 40));
        jPanel1.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 643, 420, 50));
        jPanel1.add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 713, 410, 60));
        jPanel1.add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 793, 420, 50));
        jPanel1.add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(770, 863, 410, 60));

        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jPanel1.add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(1490, 950, 90, 40));

        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jPanel1.add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(1370, 953, 90, 40));

        lblQuestion.setFont(new java.awt.Font("Segoe UI", 1, 28)); // NOI18N
        lblQuestion.setForeground(new java.awt.Color(0, 229, 255));
        lblQuestion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jPanel1.add(lblQuestion, new org.netbeans.lib.awtextra.AbsoluteConstraints(-212, 0, 2380, 1012));

        jLabel1.setIcon(new javax.swing.ImageIcon("C:\\Users\\drishti\\OneDrive\\Documents\\pro\\Code-break\\src\\codebreak\\ui\\Game1.jpg.jpg")); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 290, 2170, 750));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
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
        java.awt.EventQueue.invokeLater(() -> new Level1Frame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblQuestion;
    private javax.swing.JLabel lblQuestionNo;
    // End of variables declaration//GEN-END:variables
}
