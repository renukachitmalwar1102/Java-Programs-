/*import javax.swing.*;
import java.awt.event.*;

public class StudentFrame extends JFrame implements ActionListener {
    JTextField t3, t4;
    JButton b1, b2;
    JLabel l1, l2;
    static int count=0;

    StudentFrame() {
        super("Login");

        // Use labels instead of text fields for prompts
        l1 = new JLabel("Enter USERID:");
        l2 = new JLabel("Enter Password:");
        t3 = new JTextField();
        t4 = new JTextField();
        b1 = new JButton("Submit");
        b2 = new JButton("Reset");

        setLayout(null);

        // Set bounds
        l1.setBounds(50, 50, 100, 30);
        t3.setBounds(170, 50, 150, 30);
        l2.setBounds(50, 100, 100, 30);
        t4.setBounds(170, 100, 150, 30);
        b1.setBounds(100, 170, 100, 30);
        b2.setBounds(220, 170, 100, 30);

        // Add components
        add(l1);
        add(t3);
        add(l2);
        add(t4);
        add(b1);
        add(b2);

        // Add listeners
        b1.addActionListener(this);
        b2.addActionListener(this);

        // Frame settings
        setSize(440, 300);
        setLocation(200, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
      
    @Override
    public void actionPerformed(ActionEvent e) {
        //  Correct method name: getSource() (case-sensitive)
        if (e.getSource() == b1) {
            // Compare text using .getText() and .equals()
            String user = t3.getText();
            String pass = t4.getText();
            count++;

            if (user.equals("math") && pass.equals("imca")) {
                JOptionPane.showMessageDialog(this, "Login Successful");
            } else {
                 
                JOptionPane.showMessageDialog(this, "Invalid username or password");
                }

               if(count==3){
                JOptionPane.showMessageDialog(this,"Login limit exceed");
                dispose();

                
            }
        } else if (e.getSource() == b2) {
            // Reset fields
            t3.setText("");
            t4.setText("");
        }
    }

    public static void main(String[] args) {
        new StudentFrame();
    }
}*/
/*import javax.swing.*;
import java.awt.event.*;

public class StudentFrame extends JFrame implements ActionListener {
    JTextField t3, t4,t5;
    JButton b1, b2,b3;
    JLabel l1, l2,l3;

    StudentFrame() {
        super("Login");

        // Use labels instead of text fields for prompts
        l1 = new JLabel("Student name");
        l2 = new JLabel("Student Class:");
        l3 = new JLabel("Student Dept:");
l
        t3 = new JTextField();
        t4 = new JTextField();
        t5 = new JTextField();
        b1 = new JButton("Submit");
        b2 = new JButton("Reset");
        b3 = new JButton("Exit");

        setLayout(null);

        // Set bounds
        l1.setBounds(50, 50, 100, 30);
        t3.setBounds(170, 50, 150, 30);
        l2.setBounds(50, 100, 100, 30);
        t4.setBounds(170, 100, 150, 30);
        l3.setBounds(50,150,100,30);
        t5.setBounds(230,150,150,30);
        b1.setBounds(100, 170, 100, 30);
        b2.setBounds(220, 170, 100, 30);
        b3.setBounds(300,170,100,30);

        // Add components
        add(l1);
        add(t3);
        add(l2);
        add(t4);
        add(l3);
        add(t5);
        add(b1);
        add(b2);
        add(b3);

        // Add listeners
        b1.addActionListener(this);
        b2.addActionListener(this);
         b3.addActionListener(this);

        // Frame settings
        setSize(540, 380);
        setLocation(200, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       
        if (e.getSource() == b1) {
            // Compare text using .getText() and .equals()
            String user = t3.getText();
            String pass = t4.getText();
            String depart = t5.getText();

            if (user.equals("math") && pass.equals("imca") && depart.equals("Mathematics")) {
                JOptionPane.showMessageDialog(this, "Login Successful");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password");
            }
        } else if (e.getSource() == b2) {
            // Reset fields
            t3.setText("");
            t4.setText("");
        }
          else if (e.getSource()==b3){
             int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit?",
                    "Exit Confirmation",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }
    

    public static void main(String[] args) {
        new StudentFrame();
    }
}*/
import javax.swing.*;
import java.awt.event.*;

public class StudentInfo extends JFrame implements ActionListener {
    JTextField t3, t4, t5;
    JButton b1, b2, b3, b4;
    JLabel l1, l2, l3;
    static int num = 3;
    static int i = 1;

    StudentInfo() {
        super("Student Details");

        // Labels
        l1 = new JLabel("Student Name:");
        l2 = new JLabel("Student Class:");
        l3 = new JLabel("Student Dept:");

        // Text fields
        t3 = new JTextField();
        t4 = new JTextField();
        t5 = new JTextField();

        // Buttons
        b1 = new JButton("Submit");
        b2 = new JButton("Display Info");
        b3 = new JButton("Exit");
        b4 = new JButton("Reset");

        setLayout(null);

        // Set bounds
        l1.setBounds(50, 50, 120, 30);
        t3.setBounds(180, 50, 150, 30);

        l2.setBounds(50, 100, 120, 30);
        t4.setBounds(180, 100, 150, 30);

        l3.setBounds(50, 150, 120, 30);
        t5.setBounds(180, 150, 150, 30);

        b1.setBounds(50, 210, 100, 30);
        b2.setBounds(160, 210, 120, 30);
        b3.setBounds(290, 210, 100, 30);
        b4.setBounds(400, 210, 100, 30);

        // Add components
        add(l1); add(t3);
        add(l2); add(t4);
        add(l3); add(t5);
        add(b1); add(b2); add(b3); add(b4);

        // Add listeners
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        b4.addActionListener(this);

        // Frame settings
        setSize(550, 350);
        setLocation(200, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == b1) { // Submit
            String user = t3.getText();
            String cls = t4.getText();
            String dept = t5.getText();

            if (user.equals("math") && cls.equals("imca") && dept.equals("Mathematics")) {
                JOptionPane.showMessageDialog(this, "Login Successful");
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password");
            }
        }

        else if (src == b2) { // Display info
            i++;
            if (i <= num) {
                String user = t3.getText();
                String cls = t4.getText();
                String dept = t5.getText();

                if (!user.isEmpty() && !cls.isEmpty() && !dept.isEmpty()) {
                    JOptionPane.showMessageDialog(this,
                        "Name: " + user + "\nClass: " + cls + "\nDept: " + dept);
                } else {
                    JOptionPane.showMessageDialog(this, "Please fill in all details first!");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Maximum display limit reached!");
            }
        }

        else if (src == b4) { // Reset
            t3.setText("");
            t4.setText("");
            t5.setText("");
        }

        else if (src == b3) { // Exit
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit?",
                    "Exit Confirmation",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }

    public static void main(String[] args) {
        new StudentInfo();
    }
}

/*import javax.swing.*;
import java.awt.event.*;

public class StudentInfoForm extends JFrame implements ActionListener {
    JTextField t3, t4,t5;
    JButton b1, b2,b3;
    JLabel l1, l2,l3;

    StudentInfoForm() {
        super("Student Details");

        // Use labels instead of text fields for prompts
        l1 = new JLabel("Student name");
        l2 = new JLabel("Student Class:");
        l3 = new JLabel("Student Dept:");

        t3 = new JTextField();
        t4 = new JTextField();
        t5 = new JTextField();
        b1 = new JButton("Submit");
        b2 = new JButton("Display info ");
        b3 = new JButton("Exit");

        setLayout(null);

        // Set bounds
        l1.setBounds(50, 50, 100, 30);
        t3.setBounds(170, 50, 150, 30);
        l2.setBounds(50, 100, 100, 30);
        t4.setBounds(170, 100, 150, 30);
        l3.setBounds(50,150,100,30);
        t5.setBounds(230,150,150,30);
        b1.setBounds(100, 170, 100, 30);
        b2.setBounds(220, 170, 100, 30);
        b3.setBounds(300,170,100,30);

        // Add components
        add(l1);
        add(t3);
        add(l2);
        add(t4);
        add(l3);
        add(t5);
        add(b1);
        add(b2);
        add(b3);

        // Add listeners
        b1.addActionListener(this);
        b2.addActionListener(this);
         b3.addActionListener(this);

        // Frame settings
        setSize(540, 380);
        setLocation(200, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setVisible(true);
    }
      
      

    @Override
    public void actionPerformed(ActionEvent e) {
       
        if (e.getSource() == b1) {
            // Compare text using .getText() and .equals()
            String user = t3.getText();
            String pass = t4.getText();
            String depart = t5.getText();

            if (user.equals("math") && pass.equals("imca") && depart.equals("Mathematics")) {
                JOptionPane.showMessageDialog(this, "Login Successful");
                
            } else {
                JOptionPane.showMessageDialog(this, "Invalid username or password");
            }
        } else if (e.getSource() == b2) {
               String user = t3.getText();
            String pass = t4.getText();
            String depart = t5.getText();
            // Ensure values are not null
            if (user != null && depart != null) {
                JOptionPane.showMessageDialog(this, 
                    "Name: " + user + "\nClass: " + pass + "\nDept: " + depart);
            } else {
                JOptionPane.showMessageDialog(this, 
                    "Please submit details first!");
            }
           
        }
          else if (e.getSource()==b3){
             int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit?",
                    "Exit Confirmation",
                    JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }
    

    public static void main(String[] args) {
        new StudentInfoForm();
    }
}

class StudentFormDisplay extends JFrame implements ActionListener{
JLabels l1,l2,l3;
JButton b1;

StudentInfoDisplay(String name , String class , String department){

        l1 = new JLabel("Student name"+ name);
        l2 = new JLabel("Student Class:"+ class);
        l3 = new JLabel("Student Dept:"+ department);
         
        b1 = new JButton("Close");
        // set bounds
      l1.setBounds(50,100,150,30);
      l2.setBounds(50,135,150,30);
      l3.setBounds(50,175,150,30);
       b1.setBounds(50,250,50,20);

//add components */




