/*import java.sql.*;
import java.util.Scanner;
public class prepstatement {
public static void main(String[] args){
Scanner sc = new Scanner (System.in);
try{
System.out.println("1");
Class.forName("com.mysql.cj.jdbc.Driver");
System.out.println("Driver Loaded Successfully");

Connection con = DriverManager.getConnection(
"jdbc:mysql://localhost:3306/mathematics_department",
                "root",
                "W7301@jqir#");

System.out.println("Connection Done Successfully");
 PreparedStatement ps= con.prepareStatement("SELECT * FROM mathematics_department.students WHERE nam=?");
System.out.println("Enter Student Name: ");
String name= sc.nextLine();
ps.setString(1,name);
 ResultSet rs = ps.executeQuery("SELECT * students;");
            System.out.println("3");
            while(rs.next()){
                  System.out.println("Student name =" +rs.getString("nam") + "  id =  " +rs.getInt("roll_no")); }
con.close();}
catch (Exception e) {
           
        }
    }
}*/


import java.sql.*;
import java.util.Scanner;

public class prepstatement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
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

            // ✅ Use correct SQL — no schema prefix needed here
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM students WHERE nam = ?"
            );

            System.out.print("Enter Student Name: ");
            String name = sc.nextLine();
            ps.setString(1, name);

            // ✅ Execute query properly
            ResultSet rs = ps.executeQuery();

            System.out.println("\n--- Student Details ---");
            boolean found = false;
            while (rs.next()) {
                found = true;
                System.out.println(
                    "Roll No: " + rs.getInt("roll_no") +
                    " | Name: " + rs.getString("nam") +
                    " | Address: " + rs.getString("address") +
                    " | Course: " + rs.getString("courses") +
                    " | Age: " + rs.getInt("age") +
                    " | Gender: " + rs.getString("gender") +
                    " | Blood Group: " + rs.getString("blood_group") +
                    " | Class: " + rs.getString("class") +
                    " | Department: " + rs.getString("dept")
                );
            }

            if (!found) {
                System.out.println("No record found for name: " + name);
            }

            // ✅ Close all resources
            rs.close();
            ps.close();
            con.close();
            sc.close();

        } catch (Exception e) {
            e.printStackTrace(); // Show real error
        }
    }
}




