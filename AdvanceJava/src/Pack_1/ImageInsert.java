package Pack_1;

import java.io.File;
import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class ImageInsert {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sampledatabase", "root", "root");
			File f1 = new File("image.jpg");
			FileInputStream fis = new FileInputStream(f1);
			PreparedStatement stmt = con.prepareStatement("insert into imagetable values(?, ?)");
			stmt.setInt(1, 100);
			stmt.setBinaryStream(2, fis, (int)f1.length());
			int i = stmt.executeUpdate();
			System.out.println("image inserted " + i);
		} catch (Exception e) {
			System.out.println(e);
		}

	}

}
