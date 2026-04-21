package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class EmplyoeeDao {
	public void insertData() throws Exception {
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/Amazon_db", "root", "Payal24May");
		PreparedStatement ps = con.prepareStatement("insert into customer(name ,address ,gender,age)values(?,?,?,?)");
		ps.setString(1, "Shyam");
		ps.setString(2, "pune");
		ps.setString(3, "male");
		ps.setInt(4, 22);
		int a = ps.executeUpdate();
		if (a > 0) {
			System.out.println("Data is inserted");

		} else {
			System.out.println("Data is not inserted");
		}

		con.close();
	}

	public void deletData() throws Exception {

		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection c = DriverManager.getConnection("jdbc:mysql://localhost:3306/Amazon_db", "root", "Payal24May");
		PreparedStatement ps = c.prepareStatement("delete from customer where id =?");
		ps.setInt(1, 2);
		int a = ps.executeUpdate();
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
		PreparedStatement ps = c.prepareStatement("update customer set address='solapur' where id =?");
		ps.setInt(1, 5);
		int a = ps.executeUpdate();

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
		PreparedStatement ps=c.prepareStatement("Select * from customer");
		ResultSet rs=ps.executeQuery();
		if(rs.next()) {
			System.out.println(rs.getInt(1) + "  " + rs.getString(2) + " " + rs.getString(3) + " " + rs.getString(4)+" "+rs.getInt(5));
			
		}else {
			System.out.println("not select");
		}
		
	}

}
