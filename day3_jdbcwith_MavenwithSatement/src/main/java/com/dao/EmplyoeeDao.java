package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class EmplyoeeDao {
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
		con.close();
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
		c.close();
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
		c.close();

	}

	public void getAllData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Amazon_db", "root", "Payal24May");
		Statement s = c.createStatement();
		ResultSet rs = s.executeQuery("Select * from customer ");
		while (rs.next()) {
			System.out.println(rs.getInt(1) + "  " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getString(4)+" "+rs.getInt(5));
		}
		c.close();

	}

}
