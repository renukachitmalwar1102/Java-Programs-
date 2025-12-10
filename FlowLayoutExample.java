import javax.swing.*;
import java.awt.*;

public class FlowLayoutExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("FlowLayout Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);

        // Setting the layout to FlowLayout
        frame.setLayout(new FlowLayout());

        // Adding buttons
       
		frame.add(new JButton("Button 1"));
        frame.add(new JButton("Button 2"));
        frame.add(new JButton("Button 3"));
        frame.add(new JButton("Button 4"));
        frame.add(new JButton("Button 5"));
		frame.add(new JButton("Button 6"));
		 frame.add(new JButton("Button 7"));

        frame.setVisible(true);
    }
}
