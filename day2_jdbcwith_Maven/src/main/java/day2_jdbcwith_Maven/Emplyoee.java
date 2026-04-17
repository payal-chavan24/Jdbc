package day2_jdbcwith_Maven;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Emplyoee {
	public void insertData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Amazon_db", "root", "Payal24May");
		Statement s = con.createStatement();
		int a = s.executeUpdate(
				"insert into Customer (name,address,gender,age)values('Payal','indi','female',22),('Shyam','washim','male',22),('Raju','nashik','male',29),('gita','pune','female',20)");
		if (a > 0) {
			System.out.println("Data is inserted...!");

		} else {
			System.out.println("Data is not inserted....!");
		}
	}

	public void deletData() throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Amazon_db", "root", "Payal24May");
		Statement s = c.createStatement();
		int a = s.executeUpdate("delete from  Customer where name='Raju'");
		if (a > 0) {
			System.out.println("Data is deleted...!");

		} else {
			System.out.println("Data is not deleted....!");
		}
	}
		public void updateData() throws Exception {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Amazon_db", "root", "Payal24May");
			Statement s = c.createStatement();
			int a = s.executeUpdate("update customer set name='gitabai' where name ='gita'");
			if (a > 0) {
				System.out.println("Data is updated...!");

			} else {
				System.out.println("Data is not updated...!");
			}
		

	}

}
