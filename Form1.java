import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JRadioButton;
import javax.swing.JCheckBox;
import javax.swing.JPasswordField;

import java.awt.event.*;

public class Form1 extends JFrame implements ActionListener
{
    JLabel l1,l2,l3,l4,l5;
    JTextField t1;
    JPasswordField p1;
    JButton submit,reset,exit;
    JRadioButton math,cs,phy;
    ButtonGroup bg;
    JCheckBox advJava,dotNet,ml;
    JComboBox<String> city;
    public Form1()
    {
        setSize(400,700);
        setLocation(50,100);
        l1=new JLabel("Enter Your User ID");
        l2=new JLabel("Enter Your Password");
        l3=new JLabel("Select Your Major");
        l4=new JLabel("Select Your Elective");
        l5=new JLabel("Select Your Centre");
        t1=new JTextField();
        p1=new JPasswordField();
        math=new JRadioButton("Mathematics");
        cs=new JRadioButton("CS");
        phy=new JRadioButton("Physics");
        bg=new ButtonGroup();
        bg.add(math);
        bg.add(cs);
        bg.add(phy);
        advJava=new JCheckBox("Advanced Java");
        dotNet=new JCheckBox("DOT NET");
        ml=new JCheckBox("Machine Learning");
        String cities[]={"Pune","Nashik","Nagpur"};
        city=new JComboBox<> (cities);
        city.addItem("Mumbai");
        submit=new JButton("Submit");
        reset=new JButton("Reset");
        exit=new JButton("Exit");
        l1.setBounds(50,50,150,20);
        t1.setBounds(200, 50, 100, 20);
        l2.setBounds(50,120,150,20);
        p1.setBounds(200, 120, 100, 20);
        l3.setBounds(50,190,200,20);
        math.setBounds(60,220,100,20);
        cs.setBounds(60,250,100,20);
        phy.setBounds(60,280,100,20);
        l4.setBounds(50,330,200,20);
        advJava.setBounds(60,360,100,20);
        dotNet.setBounds(60,390,100,20);
        ml.setBounds(60,420,100,20);
        l5.setBounds(50,470,200,20);
        city.setBounds(60,490,100,20);
        submit.setBounds(50, 520, 75, 20);
        reset.setBounds(130, 520, 75, 20);
        exit.setBounds(210, 520, 75, 20);
        add(l1);
        add(t1);
        add(l2);
        add(p1);
        add(l3);
        add(math);
        add(cs);
        add(phy);
        add(l4);
        add(advJava);
        add(dotNet);
        add(ml);
        add(l5);
        add(city);
        add(submit);
        add(reset);
        add(exit);
        setTitle("Form");

        submit.addActionListener(this);
        reset.addActionListener(this);
        exit.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==submit)
        {
            String major="";
            if (math.isSelected()) 
            {
                major="C++";
            }
            else if (cs.isSelected()) 
            {
                major="Java";
            }
            else if (phy.isSelected()) 
            {
                major="Python";
            }
            String elective="";
            if (advJava.isSelected()) 
            {
                elective+="[Advanced Java] ";
            }
            if (dotNet.isSelected()) 
            {
                elective+="[DOT NET] ";
            }
            if (ml.isSelected()) 
            {
                elective+="[Machine Learning] ";
            }
            if(elective.equals(""))
            {
                elective="Not Selected";
            }
            String ct="";
            ct+=city.getSelectedItem();
            if(ct.equals(""))
            {
                ct="Not Selected";
            }
            if(p1.getText().equals("@"+t1.getText()))
            {
            JOptionPane.showMessageDialog(this,"Info saved Successfully");
            new Display(t1.getText(),major,elective,ct);
            }
            else JOptionPane.showMessageDialog(this,"Wrong Password");
        }
        if(e.getSource()==reset)
        {
            t1.setText("");
            p1.setText("");
        }
        if(e.getSource()==exit)
        {
            JOptionPane.showMessageDialog(this,"Exiting Window");
            System.exit(0);
        }
    }
    public static void main(String[] args) 
    {
        new Form1();
    }//end of main
}//end of class

class Display extends JFrame implements ActionListener
{
    JLabel l1,l2,l3,l4;
    JButton exit;
    public Display(String u,String m, String el, String ct)
    {
        setSize(400,700);
        setLocation(50,100);
        l1=new JLabel("User ID: "+u);
        l2=new JLabel("Major: "+m);
        l3=new JLabel("Electives: "+el);
        l4=new JLabel("Centre: "+ct);
        exit=new JButton("Exit");
        l1.setBounds(50,50,150,20);
        l2.setBounds(50,80,150,20);
        l3.setBounds(50,110,400,20);
        l4.setBounds(50,140,200,20);
        exit.setBounds(100, 180, 200, 20);
        add(l1);
        add(l2);
        add(l3);
        add(l4);
        add(exit);
        setTitle("Student Information");

        exit.addActionListener(this);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e)
    {
        if(e.getSource()==exit)
        {
            JOptionPane.showMessageDialog(this,"Exiting Window");
            dispose();
        }
    }
}//end of class