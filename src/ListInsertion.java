import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.ArrayList;
import java.sql.ResultSet;

class Employee {
	int Empid;
	String Empname;
	String Dept;
	double Salary;
	
	public Employee(int Empid, String Empname , String Dept , double Salary) {
		this.Empid = Empid;
		this.Empname =Empname;
		this.Dept = Dept;
		this.Salary = Salary;
	}
}
public class ListInsertion {
	public static void main(String [] args) throws Exception {
		Connection con = DBConn.getConn();
		String sql = "INSERT INTO emp (Empid,Empname,Dept,Salary) VALUES (?, ?,?,?)";
		PreparedStatement pstmt = con.prepareStatement(sql);
		
		//Employee List
		ArrayList<Employee> employees = new ArrayList<>();
		employees.add(new Employee(101,"Roshitha","CSE",90000));
		employees.add(new Employee(102,"Rushitha","CSE",100000));
		employees.add(new Employee(103,"Harini","CSE",110000));
		
		for(Employee emp : employees) {
			// Check if ID already exists
			PreparedStatement checkStmt = con.prepareStatement("SELECT COUNT(*) FROM emp WHERE Empid = ?");
			checkStmt.setInt(1, emp.Empid);
			ResultSet rs = checkStmt.executeQuery();
			rs.next();
			int count = rs.getInt(1);
			rs.close();
			checkStmt.close();
			
			if(count == 0) { // only add if not exists
				pstmt.setInt(1, emp.Empid);
				pstmt.setString(2, emp.Empname);
				pstmt.setString(3, emp.Dept);
				pstmt.setDouble(4,emp.Salary);
			}		
		}
	}
}