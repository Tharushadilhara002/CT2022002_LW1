import javax.swing.*;
import java.awt.*;

public class Q2 {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Welcome to Java");

        JLabel label = new JLabel("Welcome to Java");
        label.setFont(new Font("Serif", Font.BOLD, 40));

        frame.add(label);
        frame.setSize(600, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}