package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;



public class MysqljavaStatementsDemoOne {

	public static void main(String[] args) {
		try {
			//Load and Register Mysql driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			//establish connection
			Connection conn=DriverManager.getConnection("jdbc:mysql://localhost:3306/luminar_july","root","ranju@1122");
//-------TO FETCH DATA FROM THE DATABASE-------
			//create statement object to send queries to db
//			Statement stmt=conn.createStatement();

			//execute query =rs virtual table to store the result of executable query
//			ResultSet rs=stmt.executeQuery("select * from students");
		//to fetch each row column
//		while(rs.next()) {
//			System.out.println(
//					rs.getInt(1)+" "+
//					rs.getString(2)+" "+
//					rs.getInt(3)+" "+
//					rs.getDouble(4)+" "+
//					rs.getString(5)
//					);
//		}
//		rs.close();
//		stmt.close();
//		conn.close();
//			----------------
//			-----TO ADD DATA TO THE DB-------
		Statement stmt=conn.createStatement();
		String sql="INSERT INTO students VALUES('Zyan',25,8.9,'Active')";
		int rows=stmt.executeUpdate(sql);
		System.out.println("Rows Added" +rows);
		
//		----fetch dara---
		//execute query =rs virtual table to store the result of executable query
		ResultSet rs=stmt.executeQuery("select * from students");
	//to fetch each row column
	while(rs.next()) {
		System.out.println(
				rs.getInt(1)+" "+
				rs.getString(2)+" "+
				rs.getInt(3)+" "+
				rs.getDouble(4)+" "+
				rs.getString(5)
				);
	}
	rs.close();
		stmt.close();
		conn.close();
		} catch (Exception e) {
		}

	}

}
