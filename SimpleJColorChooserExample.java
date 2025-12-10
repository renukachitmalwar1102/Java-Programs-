import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleJColorChooserExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple JColorChooser Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        // Button to open the color chooser
        JButton button = new JButton("Open Color Chooser");
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Create a color chooser dialog
                Color selectedColor = JColorChooser.showDialog(null, "Choose a Color", Color.BLACK);
                
                if (selectedColor != null) {
                    // If a color is chosen, display the RGB value of the color
                    JOptionPane.showMessageDialog(null, 
                        "Selected Color: " + selectedColor.toString());
                }
            }
        });

        frame.add(button);
        frame.setVisible(true);
    }
}
