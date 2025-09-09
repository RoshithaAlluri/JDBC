import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class JDBC_Delete {
    public static void main(String[] args) throws Exception {
        Connection con = DBConn.getConn(); // get connection
        Statement stmt = con.createStatement();
        Scanner sc = new Scanner(System.in);

        // Taking user input
        System.out.println("Enter empid to delete:");
        String Empid = sc.nextLine();

        // Delete query
        int i = stmt.executeUpdate("DELETE FROM emp WHERE Empid = '" + Empid + "'");

        // Output message
        if (i == 1)
            System.out.println("Record deleted successfully.");
        else
            System.out.println("No record found with Empid " + Empid);

        // Closing resources
        stmt.close();
        con.close();
        sc.close();
    }
}
