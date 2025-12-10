/*import java.sql.*;

public class jdbcdemo {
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

            Statement st = con.createStatement();
            System.out.println("2");
            int rows = st.executeUpdate("INSERT INTO mathematics_department.students " +
    "(roll_no, nam, address, courses, age, gender, `class`, dept) " +
    "VALUES (24092003, 'Ram', 'UP', 'IMCA-1', 23, 'M', 'IMCA 2', 'Statistics')");

 System.out.println("ROW INSERTED ");

            ResultSet rs = st.executeQuery("SELECT * FROM mathematics_department.students;");
            System.out.println("3");
            while(rs.next()){
                  System.out.println("Student name =" +rs.getString(2) + "  id =  " +rs.getInt(1)); }

           

           
            con.close(); // Always close connection
        } catch (Exception e) {
           
        }
    }
}*/
import java.sql.*;

public class jdbcdemo {
    public static void main(String[] args) {
        try {
            System.out.println("1");
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Driver Loaded Successfully");

            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/maths_department",
                "root",
                "W7301@jqir#"
            );
            System.out.println("Connection Done Successfully");

            Statement st = con.createStatement();

            //  Insert first
            int rows = st.executeUpdate(
                "INSERT INTO mathematics_department.students " +
                "(roll_no, nam, address, courses, age, gender, `class`, dept) " +
                "VALUES (24092003, 'Ram', 'UP', 'IMCA-1', 23, 'M', 'IMCA 2', 'Statistics')"
            );
            System.out.println(rows + " row(s) inserted successfully.");

            // ✅ Then select to confirm
            ResultSet rs = st.executeQuery("SELECT * FROM students;");
            System.out.println("Fetching records...");
            while (rs.next()) {
                System.out.println("Student name = " + rs.getString(2) +
                                   " id= "+ rs.getInt(1));            }

            // ✅ Close everything
            rs.close();
            st.close();
            con.close();
            System.out.println("Connection closed.");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

