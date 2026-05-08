package Pack_1;
import java.sql.DriverManager;
import java.util.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;

public class DatabaseDemo2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		try {
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sampledatabase", "root", "root");
			PreparedStatement stmt = con.prepareStatement("update employee set name='Muzammil', salary=123456 where id=?");
			System.out.println("Enter the value of Employee No:");
			int id = sc.nextInt();
			stmt.setInt(1, id);
			int i = stmt.executeUpdate();
			System.out.println("No of records Updated "+i);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

}

/*
 * Procedure 1//insert data
 *PreparedStatement stmt = con.prepareStatement("insert into employee values(?, ?, ?)");
 * stmt.setInt(1, 1200); stmt.setString(2, "Sam"); stmt.setInt(3, 4900); int i =
 * stmt.executeUpdate();
 * 
 * stmt.setInt(1, 680); stmt.setString(2, "Mahera"); stmt.setInt(3, 8668); int j
 * = stmt.executeUpdate();
 * 
 * stmt.setInt(1, 675); stmt.setString(2, "Masira"); stmt.setInt(3, 86785); int
 * k = stmt.executeUpdate();
 * 
 * System.out.println("No Records are inserted "+i+j+k);
 */


/*
 * Procedure 2//insert data
 * PreparedStatement stmt = con.prepareStatement("insert into employee values(?, ?, ?)");
 * System.out.println("Enter the value of Employee No"); int eno = sc.nextInt();
 * 
 * System.out.println("Enter the value of Employee Name"); String ename =
 * sc.next();
 * 
 * System.out.println("Enter the value of the Employee Salary"); int esal =
 * sc.nextInt();
 * 
 * stmt.setInt(1, eno); stmt.setString(2, ename); stmt.setInt(3, esal); int i =
 * stmt.executeUpdate(); System.out.println("No of Records inserted"+i);
 */


/*
 * Procedure 3 // get data 
 * PreparedStatement stmt =
 * con.prepareStatement("select * from employee where id=?");
 * 
 * System.out.println("Enter the value of Employee No:"); int eno =
 * sc.nextInt(); stmt.setInt(1, eno); ResultSet rs = stmt.executeQuery();
 * while(rs.next()) { System.out.println(rs.getInt(1) + "\t");
 * System.out.println(rs.getString(2) + "\t"); System.out.println(rs.getInt(3));
 * }
 */


/*
 * Procedure 4 // get data
 * PreparedStatement stmt =
 * con.prepareStatement("select * from employee where id=?");
 * 
 * System.out.println("Enter the value of Employee No:"); int eno =
 * sc.nextInt(); stmt.setInt(1, eno); ResultSet rs = stmt.executeQuery();
 * ResultSetMetaData metadata = rs.getMetaData(); int columncount =
 * metadata.getColumnCount(); System.out.println("The No of columns in a table"
 * + columncount); for(int i=1; i<=columncount; i++) {
 * System.out.println(metadata.getColumnName(1) + "\t");
 * System.out.println(metadata.getColumnName(2) + "\t");
 * System.out.println(metadata.getColumnName(3)); } while(rs.next()) {
 * System.out.println(rs.getInt(1) + "\t"); System.out.println(rs.getString(2) +
 * "\t"); System.out.println(rs.getInt(3)); }
 */

/*
 * Procedure 5 // get all table data
 * Statement stmt = con.createStatement(); ResultSet rs =
 * stmt.executeQuery("Select distinct id, name, salary from employee");
 * ResultSetMetaData metadata = rs.getMetaData(); int columncount =
 * metadata.getColumnCount(); System.out.println("The No of columns in a table"
 * + columncount); for(int i=1; i<=columncount; i++) {
 * System.out.println(metadata.getColumnName(1) + "\t");
 * System.out.println(metadata.getColumnName(2) + "\t");
 * System.out.println(metadata.getColumnName(3)); } while(rs.next()) {
 * System.out.println(rs.getInt(1) + "\t"); System.out.println(rs.getString(2)
 * +"\t"); System.out.println(rs.getInt(3)); }
 */


/*
 * Procedure 6 // delete data
 * PreparedStatement stmt =
 * con.prepareStatement("delete from employee where id=?");
 * System.out.println("Enter the value of Employee No:"); int id = sc.nextInt();
 * stmt.setInt(1, id); int i = stmt.executeUpdate();
 * System.out.println("No of records deleted "+i);
 */


/*
 * Procedure 7 // update data
 * PreparedStatement stmt = con.
 * prepareStatement("update employee set name='Muzammil', salary=123456 where id=?"
 * ); System.out.println("Enter the value of Employee No:"); int id =
 * sc.nextInt(); stmt.setInt(1, id); int i = stmt.executeUpdate();
 * System.out.println("No of records Updated "+i);
 */