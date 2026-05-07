package Pack_1;
import java.sql.DriverManager;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class DatabaseDemo2 {

	public static void main(String[] args) {
		try {
			DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sampledatabase", "root", "root");
			PreparedStatement stmt = con.prepareStatement("insert into employee values(?, ?, ?)");
			
			stmt.setInt(1, 1200);
			stmt.setString(2, "Sam");
			stmt.setInt(3, 4900);
			int i = stmt.executeUpdate();
			
			stmt.setInt(1, 680);
			stmt.setString(2, "Mahera");
			stmt.setInt(3, 8668);
			int j = stmt.executeUpdate();
			
			stmt.setInt(1, 675);
			stmt.setString(2, "Masira");
			stmt.setInt(3, 86785);
			int k = stmt.executeUpdate();
			
			System.out.println("No Records are inserted "+i+j+k);
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

}
