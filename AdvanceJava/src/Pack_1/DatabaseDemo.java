package Pack_1;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

public class DatabaseDemo {

	public static void main(String[] args) throws Exception {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection
					("jdbc:mysql://localhost:3306/sampledatabase","root","root");
			System.out.println("Connection created");
			Statement stmt = con.createStatement();
			stmt.executeUpdate("create table student (stNo int, stName varchar(50), stMarks int)");
			System.out.println("Table is created");
			
			con.close();
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

}



/*
 * //ResultSet res = stmt.executeQuery("select * from employee");
 * //while(res.next()) { // System.out.println(res.getInt(1) + "\t" +
 * res.getString(2) + "\t" + res.getInt(3)); //}
 */