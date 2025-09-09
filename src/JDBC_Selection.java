import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class JDBC_Selection {
    public static void main(String[] args) throws Exception {
        // Get connection from DBConn class
        Connection con = DBConn.getConn();
        Statement stmt = con.createStatement();

        // Execute SELECT query
        ResultSet rs = stmt.executeQuery("SELECT * FROM emp");

        // Display column headers
        System.out.println("Empid\tEmpname\t\tDept\tSalary");
        System.out.println("----------------------------------------------");

        // Loop through the ResultSet and print each record
        while (rs.next()) {
            String Empid = rs.getString("Empid");  // 'id' is empid
            String Empname = rs.getString("Empname");
            String Dept = rs.getString("Dept");
            double Salary = rs.getDouble("Salary");

            System.out.println(Empid + "\t" + Empname + "\t\t" + Dept + "\t\t" + Salary);
        }

        // Close resources
        rs.close();
        stmt.close();
        con.close();
    }
}