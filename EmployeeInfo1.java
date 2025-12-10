
import javax.swing.*;
import java.awt.event.*;
import java.sql.*;

public class EmployeeInfo1 extends JFrame implements ActionListener {

    JTextField t1, t2, t3;
    JLabel l1, l2, l3;
    JButton b1, b2, b3;

    static int count = 0;

   public EmployeeInfo1() {
        setSize(500, 600);
        setLocation(100, 100);

        l1 = new JLabel("Employee ID:");
        t1 = new JTextField();

        l2 = new JLabel("Employee Name:");
        t2 = new JTextField();

        l3 = new JLabel("Salary:");
        t3 = new JTextField();

        b1 = new JButton("Submit");
        b2 = new JButton("Reset");
        b3 = new JButton("Exit");

        l1.setBounds(50, 50, 120, 30);
        t1.setBounds(180, 50, 150, 30);

        l2.setBounds(50, 100, 120, 30);
        t2.setBounds(180, 100, 150, 30);

        l3.setBounds(50, 150, 120, 30);
        t3.setBounds(180, 150, 150, 30);

        b1.setBounds(50, 220, 80, 30);
        b2.setBounds(150, 220, 80, 30);
        b3.setBounds(250, 220, 80, 30);

        add(l1); add(t1);
        add(l2); add(t2);
        add(l3); add(t3);
        add(b1); add(b2); add(b3);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        setTitle("Employee Details");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {

        // SUBMIT BUTTON
        if (e.getSource() == b1) {
            try {
                int id = Integer.parseInt(t1.getText());
                String name = t2.getText();
                int salary = Integer.parseInt(t3.getText());

                System.out.println("1");

                Class.forName("com.mysql.cj.jdbc.Driver");
                System.out.println("Driver Loaded Successfully");

                Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/employeedetails",
                    "root",
                    "W7301@jqir#"
                );

                System.out.println("Connection Done Successfully");

                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO Employees (emp_id, name, salary) VALUES (?, ?, ?)"
                );

                ps.setInt(1, id);
                ps.setString(2, name);
                ps.setInt(3, salary);

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(
                        this,
                        "Employee Added Successfully!\n\nID: " + id +
                        "\nName: " + name +
                        "\nSalary: " + salary
                    );
                }

                // PRINT ALL RECORDS TO CONFIRM INSERT
                Statement st = con.createStatement();
                ResultSet rs = st.executeQuery("SELECT * FROM Employees");

                System.out.println("\n===== RECORDS IN DATABASE =====\n");

                while (rs.next()) {
                    System.out.println(
                        "Employee ID : " + rs.getInt("emp_id") +
                        "\nName        : " + rs.getString("name") +
                        "\nSalary      : " + rs.getInt("salary") +
                        "\n------------------------------"
                    );
                }

                rs.close();
                st.close();
                ps.close();
                con.close();

                count++;

            } catch (Exception ex) {
                ex.printStackTrace();
            }

            if (count == 2) {
                dispose();
            }
        }

        // RESET BUTTON
        if (e.getSource() == b2) {
            t1.setText("");
            t2.setText("");
            t3.setText("");
        }

        // EXIT BUTTON
        if (e.getSource() == b3) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new EmployeeInfo1();
    }
}     
