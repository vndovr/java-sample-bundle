package by.vndovr;

import javax.swing.JFrame;

/**
 * Minimal Swing application: an empty window used as the payload for the native installer build.
 *
 * <p>To package your own application, replace this class and update {@code mainClass} in
 * {@code pom.xml}.
 */
public class Hello extends JFrame {

    Hello(String title) {
        setSize(500, 500);
        setTitle(title);
    }

    public static void main(String[] args) {
        Hello window = new Hello("Hello CodeCall");
        window.setVisible(true);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
