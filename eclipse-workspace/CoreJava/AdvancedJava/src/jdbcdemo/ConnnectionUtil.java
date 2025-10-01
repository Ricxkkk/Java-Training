package jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;

//Utility class to Create Connection
public class ConnnectionUtil {

	public static Connection createConnection() throws Exception
	{
		Class.forName("com.mysql.cj.jdbc.Driver");
        Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/mysqljdbc","root","SQL@123");
        return con;

	}
}
