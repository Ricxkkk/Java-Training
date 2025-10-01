package jdbcdemo;

import java.sql.Connection;
import java.sql.Date;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JoinDemo2 {

	
	private static final String DB_URL = "jdbc:mysql://localhost:3306/collegedb";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "SQL@123";
    
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Connection conn = null;
	        Statement stmt = null;
	        ResultSet rs = null;

	        try {
	            // 1. Register JDBC driver
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            // 2. Open a connection  ->establish a connection
	            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

	            // 3. Create and execute statement
	            stmt = conn.createStatement();
	            String sql = "SELECT f.faculty_id ,f.name, f.email, " +
	                         "s.name, s.email, s.dob " +
	                         "FROM faculty f JOIN student s ON f.dept_id = s.dept_id " +
	                         "ORDER BY f.name";
	            rs = stmt.executeQuery(sql);

	            // 4. Display results
	            System.out.println("Student Records with Faculty Information");
	            System.out.println("--------------------------------------------------------------------------------------------------");
	            System.out.printf("%-3s %-10s %-10s %-30s %-12s %-10s %-20s %-15s%n",
	                    "ID", "Name", "Email", "name", "email", "dob");
	            System.out.println("--------------------------------------------------------------------------------------------------");

	            while (rs.next()) {
	                int facId = rs.getInt("faculty_id");
	                String name = rs.getString("name");
	                //String lastName = rs.getString("last_name");
	                String email = rs.getString("email");
	                Date DOB = rs.getDate("dob");
	               // double salary = rs.getDouble("salary");
	                String deptName = rs.getString("department_name");
	                String location = rs.getString("location");

	                System.out.printf("%-3d %-10s %-10s %-30s %-12s $%,-10.2f %-20s %-15s%n",
	                        facId, name, email, DOB, deptName, location);
	            }
	        } catch (ClassNotFoundException e) {
	            System.err.println("JDBC Driver not found: " + e.getMessage());
	        } catch (SQLException e) {
	            System.err.println("Database error occurred:");
	            e.printStackTrace();
	        } finally {
	            // 5. Close resources in reverse order
	            if (rs != null) {
	                try {
	                    rs.close();
	                } catch (SQLException e) {
	                    System.err.println("Error closing ResultSet: " + e.getMessage());
	                }
	            }
	            if (stmt != null) {
	                try {
	                    stmt.close();
	                } catch (SQLException e) {
	                    System.err.println("Error closing Statement: " + e.getMessage());
	                }
	            }
	            if (conn != null) {
	                try {
	                    conn.close();
	                } catch (SQLException e) {
	                    System.err.println("Error closing Connection: " + e.getMessage());
	                }
	            }
	        }
	}

}
