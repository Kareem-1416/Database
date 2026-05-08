package Pack_1;

import java.sql.Blob;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.io.FileOutputStream;

public class RetriveImage {

	public static void main(String[] args) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/sampledatabase", "root", "root");
			Statement stmt = con.createStatement();
			ResultSet rs = stmt.executeQuery("select * from imagetable where imgNo=100");
			rs.next();
			Blob b1 = rs.getBlob(2);
			byte[] b2 = b1.getBytes(1, (int) (b1.length()));
			FileOutputStream fos = new FileOutputStream("image.jpg");
			fos.write(b2);
			System.out.println("Image is Retrived from Databse");
			
		}
		catch(Exception e) {
			System.out.println(e);
		}
	}

}
