import javax.swing.*;
import java.awt.event.*;

public class MyFrame extends JFrame implements ActionListener {
    JTextField t1, t2, t3;
    JButton b1, b2, b3, b4, b5; // b5 = Reset

    MyFrame() {
        super("Java IMCA");

        // Create components
        t1 = new JTextField();
        t2 = new JTextField();
        t3 = new JTextField();
        b1 = new JButton("Add");
        b2 = new JButton("Subtract");
        b3 = new JButton("Multiply");
        b4 = new JButton("Divide");
        b5 = new JButton("Reset");

        // Set layout
        setLayout(null);

        // Set positions
        t1.setBounds(50, 50, 210, 30);
        t2.setBounds(50, 90, 210, 30);
        t3.setBounds(50, 250, 210, 30);

        b1.setBounds(50, 150, 100, 35);   // Add
        b2.setBounds(160, 150, 100, 35);  // Subtract
        b3.setBounds(50, 200, 100, 35);   // Multiply
        b4.setBounds(160, 200, 100, 35);  // Divide
        b5.setBounds(105, 290, 100, 35);  // Reset (centered below)

        // Add components
        add(t1);
        add(t2);
        add(t3);
        add(b1);
        add(b2);
        add(b3);
        add(b4);
        add(b5);

        // Add event listeners
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);
        b5.addActionListener(this);

        // Frame settings
        setSize(330, 400);
        setLocation(200, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    // Handle button clicks
    public void actionPerformed(ActionEvent e) {
        try {
            // Reset button
            if (e.getSource() == b5) {
                t1.setText("");
                t2.setText("");
                t3.setText("");
                return; // Exit method early
            }

            int n1 = Integer.parseInt(t1.getText());
            int n2 = Integer.parseInt(t2.getText());

            if (e.getSource() == b1) { // Add
                t3.setText(String.valueOf(n1 + n2));
            } 
            else if (e.getSource() == b2) { // Subtract
                t3.setText(String.valueOf(n1 - n2));
            } 
            else if (e.getSource() == b3) { // Multiply
                t3.setText(String.valueOf(n1 * n2));
            } 
            else if (e.getSource() == b4) { // Divide
                if (n2 == 0) {
                    t3.setText("Invalid (div by 0)");
                } else {
                    double div = (double) n1 / n2;
                    t3.setText(String.valueOf(div));
                }
            }

        } catch (NumberFormatException ex) {
            t3.setText("Invalid input");
        }
    }

    public static void main(String[] args) {
        new MyFrame();
    }
}



