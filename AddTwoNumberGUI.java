import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class AddTwoNumbersGUI {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Addition of Two Integers");
        frame.setSize(350, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new GridLayout(4, 2));

        JLabel l1 = new JLabel("Enter First Number:");
        JTextField t1 = new JTextField();

        JLabel l2 = new JLabel("Enter Second Number:");
        JTextField t2 = new JTextField();

        JButton addButton = new JButton("Add");

        JLabel resultLabel = new JLabel("Result: ");

        // Button action
        addButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int num1 = Integer.parseInt(t1.getText());
                    int num2 = Integer.parseInt(t2.getText());
                    int sum = num1 + num2;

                    resultLabel.setText("Result: " + sum);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame,
                        "Please enter valid integers!",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // Adding components
        frame.add(l1);
        frame.add(t1);
        frame.add(l2);
        frame.add(t2);
        frame.add(addButton);
        frame.add(resultLabel);

        frame.setVisible(true);
    }
}