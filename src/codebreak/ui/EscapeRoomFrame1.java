
package codebreak.ui;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class EscapeRoomFrame1 extends JFrame {

    public EscapeRoomFrame1() {

        setTitle("CODEBREAK - Level 1: The Entry Chamber");

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setExtendedState(JFrame.MAXIMIZED_BOTH);

        setMinimumSize(new java.awt.Dimension(1100, 1400));

        setContentPane(new EntryChamberPanel());

        setLocationRelativeTo(null);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            EscapeRoomFrame1 frame = new EscapeRoomFrame1();

            frame.setVisible(true);

        });
    }
}

