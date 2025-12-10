import java.sql.*;
import java.util.*;

public class jdbcdemo4 {
    public static void main(String[] args) {
        try {
            System.out.println("1");
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded Successfully");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/mathematics_department",
                "root",
                "W7301@jqir#"
            );
            System.out.println("Connection Done Successfully");

            Scanner sc = new Scanner(System.in);

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO students (roll_no, nam, address, courses, age, gender, `class`, dept) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?)"
            );

            System.out.print("How many students: ");
            int n = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            for (int i = 1; i <= n; i++) {
                System.out.println("\n--- Enter details for student " + i + " ---");

                System.out.print("Roll No: ");
                int roll_no = sc.nextInt();
                sc.nextLine(); // consume newline

                System.out.print("Name: ");
                String nam = sc.nextLine();

                System.out.print("Address: ");
                String address = sc.nextLine();

                System.out.print("Course: ");
                String course = sc.nextLine();

                System.out.print("Age: ");
                int age = sc.nextInt();
                sc.nextLine(); // consume newline

                System.out.print("Gender (M/F): ");
                String gender = sc.nextLine();

                System.out.print("Class: ");
                String sclass = sc.nextLine();

                System.out.print("Department: ");
                String dept = sc.nextLine();

                // ✅ Set all 8 parameters in order
                ps.setInt(1, roll_no);
                ps.setString(2, nam);
                ps.setString(3, address);
                ps.setString(4, course);
                ps.setInt(5, age);
                ps.setString(6, gender);
                ps.setString(7, sclass);
                ps.setString(8, dept);

                int x = ps.executeUpdate();
                System.out.println("Inserted " + x + " record(s) successfully!");
            }

            // ✅ Fetch and display all students
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM students");

            System.out.println("\n--- Student Records ---");
            while (rs.next()) {
                System.out.println(
                    "Roll No: " + rs.getInt("roll_no") +
                    " | Name: " + rs.getString("nam") +
                    " | Class: " + rs.getString("class") +
                    " | Dept: " + rs.getString("dept")
                );
            }                                                        
 
            // ✅ Close all
            rs.close();
            ps.close();
            st.close();
            con.close();
            sc.close();

            System.out.println("Program finished successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
