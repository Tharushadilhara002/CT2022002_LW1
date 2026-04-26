import javax.swing.*;

public class Q3 {
    public static void main(String[] args) {

        String first = JOptionPane.showInputDialog("Enter First Name:");
        String middle = JOptionPane.showInputDialog("Enter Middle Name:");
        String last = JOptionPane.showInputDialog("Enter Last Name:");

        String fullName = first + " " + middle + " " + last;

        JOptionPane.showMessageDialog(null, fullName);
    }

}