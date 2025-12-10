/*import javax.swing.*;
import java.awt.event.*;

public class LangFrame extends JFrame implements ActionListener {
    JCheckBox cb1,cb2,cb3;
    JButton b1;
    JLabel l1;

    LangFrame() {
        super("Favourite Language");

        // Use labels instead of text fields for prompts
        l1 = new JLabel("Select ur fav lang:");
        cb1= new JCheckBox("C++");
        cb2= new JCheckBox("Python");
        cb3= new JCheckBox("Java");
         b1= new JButton("Submit");
        setLayout(null);

//set bounds 
      l1.setBounds(50, 50, 300, 30);
      cb1.setBounds(90,90,50,50);
      cb2.setBounds(90,130,50,50);
      cb3.setBounds(90,170,50,50);
      b1.setBounds(130,220,50,50);

//Add Components 
     add(l1);
     add(cb1);
     add(cb2);
     add(cb3);
     add(b1);

// Add listeners
        b1.addActionListener(this);

// Frame settings
        setSize(440, 300);
        setLocation(200, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

public void actionPerformed(ActionEvent e){
String str = "Your fav lang is : ";
if(e.getSource()==b1){
if(cb1.isSelected())
    str= str+" C++ ";
if(cb2.isSelected())
    str= str+ "Python";
if(cb3.isSelected())
   str= str+ "Java";
JOptionPane.showMessageDialog(null,str); }
}

public static void main(String[] args) {
        new LangFrame();
    }
}*/
/*
import javax.swing.*;
import java.awt.event.*;

public class LangFrame extends JFrame implements ActionListener {
    JRadioButton rb1,rb2,rb3;
    JButton b1;
    JLabel l1;

    LangFrame() {
        super("Favourite Language");

        // Use labels instead of text fields for prompts
        l1 = new JLabel("Select ur fav lang:");
        rb1= new JRadioButton("C++");
        rb2= new JRadioButton("Python");
        rb3= new JRadioButton("Java");
         b1= new JButton("Submit");
        setLayout(null);
     ButtonGroup bg= new ButtonGroup();
     bg.add(rb1);
     bg.add(rb2);
     bg.add(rb3);
      

//set bounds 
      l1.setBounds(50, 50, 300, 30);
      rb1.setBounds(90,90,50,50);
      rb2.setBounds(90,130,50,50);
      rb3.setBounds(90,170,50,50);
      b1.setBounds(130,220,150,50);

//Add Components 
     add(l1);
     add(rb1);
     add(rb2);
     add(rb3);
     add(b1);

// Add listeners
        b1.addActionListener(this);

// Frame settings
        setSize(440, 300);
        setLocation(200, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

public void actionPerformed(ActionEvent e){
String str = "Your fav lang is : ";
if(e.getSource()==b1){
if(rb1.isSelected())
    str= str+" C++ ";
if(rb2.isSelected())
    str= str+ "Python";
if(rb3.isSelected())
   str= str+ "Java";
JOptionPane.showMessageDialog(null,str); }
}

public static void main(String[] args) {
        new LangFrame();
    }
}
*/
import javax.swing.*;
import java.awt.event.*;

public class CityFrame extends JFrame implements ActionListener {
    JButton b1;
    
    JComboBox<string> cb; 
   String City[] = {"Pune","Nashik',"Nagpur","Mumbai"};
   


    LangFrame() {
        super("City Selection");

        // Use labels instead of text fields for prompts
        cb= new JComboBox<>(City);
        cb.addItem("Delhi");
        setLayout(null);

//set bounds 
      cb.setBounds(56,154,100,36);
      b1.setBounds(130,220,150,50);

//Add Components 
    add(cb);
    add(b1);
    



// Frame settings
        setSize(440, 300);
        setLocation(200, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

public void actionPerformed(ActionEvent e){
String str = "Your City is  : ";
if(e.getSource()==b1){
{
            
            ct+=city.getSelectedItem();
            if(ct.equals("")) JOptionPane.showMessageDialog(this,"You haven't selected a city");
            else JOptionPane.showMessageDialog(this,str+ct);
        }

JOptionPane.showMessageDialog(null,str); }
}

public static void main(String[] args) {
        new LangFrame();
    }
}*/

