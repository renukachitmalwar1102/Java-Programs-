import javax.swing.*;
import java.awt.event.*;

public class SimpleJFChooserExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Simple JFileChooser Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 200);

        // Button to open the file chooser
        JButton button = new JButton("Open File Chooser");
        button.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Create a file chooser
                JFileChooser fileChooser = new JFileChooser();
                
                // Open the dialog to choose a file
                int result = fileChooser.showOpenDialog(null);
                
                if (result == JFileChooser.APPROVE_OPTION) {
                    // If a file is chosen, display the file path
                    JOptionPane.showMessageDialog(null, 
                        "Selected File: " + fileChooser.getSelectedFile().getAbsolutePath());
                }
            }
        });

        frame.add(button);
        frame.setVisible(true);
    }
}
