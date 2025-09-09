import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;
public class JDBC_Insertion {
    public static void main(String[] args) throws Exception {
        Connection con = DBConn.getConn();
        Statement stmt = con.createStatement();
        Scanner sc = new Scanner(System.in);

        // Taking user input
        System.out.println("Enter empid:");
        String Empid = sc.nextLine();

        System.out.println("Enter empname:");
        String Empname = sc.nextLine();

        System.out.println("Enter department:");
        String Dept = sc.nextLine();

        System.out.println("Enter salary:");
        double Salary = sc.nextDouble();

        
        int i = stmt.executeUpdate("INSERT INTO emp (Empid,Empname,Dept,Salary) VALUES ('"
                + Empid + "', '" + Empname + "', '" + Dept + "', " + Salary + ")");

        // Output message
        if (i == 1)
            System.out.println("Record inserted successfully.");
        else
            System.out.println("Insertion failed.");

        // Closing resources
        stmt.close();
        con.close();
        sc.close();
    }
}