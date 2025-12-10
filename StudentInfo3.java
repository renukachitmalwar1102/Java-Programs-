//code of Student Info with SQL Database



import javax.swing.*;
import java.awt.event.*;
import java.sql.*;
import java.util.*;

public class StudentInfo3 extends JFrame implements ActionListener {

    JTextField t1, t2, t3;
    JLabel l1, l2, l3;
    JButton b1, b2, b3;
    static int count = 0;

    StudentInfo3() {
        setSize(400, 500);
        setLocation(100, 100);
        l1 = new JLabel("Student Name : ");
        t1 = new JTextField();
        l2 = new JLabel("Student Class : ");
        t2 = new JTextField();
        l3 = new JLabel("Student Dept : ");
        t3 = new JTextField();
        b1 = new JButton();
        b2 = new JButton();
        b3 = new JButton();
        l1.setBounds(50, 50, 120, 25);
        t1.setBounds(180, 50, 150, 25);
        l2.setBounds(50, 90, 120, 25);
        t2.setBounds(180, 90, 150, 25);
        l3.setBounds(50, 130, 120, 25);
        t3.setBounds(180, 130, 150, 25);
        b1.setBounds(50, 170, 120, 30);
        b2.setBounds(200, 170, 120, 30);
        b3.setBounds(350, 170, 120, 30);

        add(t1);
        add(t2);
        add(t3);
        add(b1);
        add(b2);
        add(b3);
        add(l1);
        add(l2);
        add(l3);
        b1.setText("Submit");
        b2.setText("Reset");
        b3.setText("Exit");
        setTitle("Student Info");
        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        String s1 = t1.getText();
        String s2 = t2.getText();
        String s3 = t3.getText();

        if (e.getSource() == b1) {
            // new StudentInfo1(s1,s2,s3);
            try {
                System.out.println("1");
                Class.forName("com.mysql.cj.jdbc.Driver");
                System.out.println("Driver Loaded Successfully");

                Connection con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/IMCA",
                        "root",
                        "pass123");
                System.out.println("Connection Done Successfully");
                Scanner sc = new Scanner(System.in);
                PreparedStatement ps = con.prepareStatement("INSERT INTO student (Name, sclass, dept) VALUES (?,  ?,?)");

                // System.out.println("How Many Students : ");
                // int n = sc.nextInt();
                // sc.nextLine();
                // for (int i = 1; i <= n; i++) {
                //     System.out.println("Enter student name: ");
                //     String name = sc.nextLine();

                //     System.out.println("Enter student class: ");
                //     String sclass = sc.nextLine();
                //     System.out.println("Enter student dept: ");
                //     String dept = sc.nextLine();

                    ps.setString(1, t1.getText());
                    ps.setString(2, t2.getText());
                    ps.setString(3, t3.getText());

                    int x = ps.executeUpdate();

                   // System.out.println("x = " + x);
                

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery("select * from student");

                while (rs.next()) {
                    System.out.println(

                            " Name: " + rs.getString(1) +
                                    "\nclass: " + rs.getString(2) +
                                    "\nDept: " + rs.getString(3));
                }

                rs.close();
                ps.close();
                con.close();

                System.out.println("2"); // ✅ keep this inside try
            }
            catch (Exception e1) {
                e1.printStackTrace();
            }
            JOptionPane.showMessageDialog(rootPane,
                    "Student Name : " + s1 + "\nStudent Class :" + s2 + "\nStudent dept :" + s3);
            count++;
            b2.doClick();

        }
        if (e.getSource() == b2) {
            t1.setText(" ");
            t2.setText(" ");
            t3.setText(" ");
        }
        if (e.getSource() == b3) {

            System.exit(0);

        }
        if (count == 3) {
            dispose();
        }
    }

    public static void main(String[] arg) {
        new StudentInfo3();
    }
}