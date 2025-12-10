import javax.swing.*;
import java.awt.event.*;

public class MouseClickCoordinates extends JFrame implements MouseListener {
    JTextField textField;

    public MouseClickCoordinates() {
        setTitle("Mouse Click Coordinates");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); // Using absolute layout for clarity

        // Create a text field
        textField = new JTextField();
        textField.setBounds(100, 200, 200, 30);
        add(textField);

        // Add mouse listener to the frame
        addMouseListener(this);

        setVisible(true);
    }

    // MouseListener methods
    public void mouseClicked(MouseEvent e) {
        // Get X and Y coordinates of mouse click
        int x = e.getX();
        int y = e.getY();

        // Display coordinates in the text field
        textField.setText("X: " + x + ", Y: " + y);
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        new MouseClickCoordinates();
    }
}