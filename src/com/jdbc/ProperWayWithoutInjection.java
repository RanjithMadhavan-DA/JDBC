package com.jdbc;

import java.sql.*;
import java.util.Scanner;

public class ProperWayWithoutInjection {

	static final String DRIVER = "com.mysql.cj.jdbc.Driver";
	static final String URL = "jdbc:mysql://localhost:3306/luminar_july";
	static final String USER = "root";
	static final String PASS_WORD = "ranju@1122";
	static Connection conn = null;
	static PreparedStatement pstmt = null;
	static ResultSet rs = null;

	// ---------CREATE TEACHER TABLE IF NOT EXIST-----------

	public static void creatTable() {
		try {
			String query = "CREATE TABLE IF NOT EXISTS teachers(" + "teacher_id INT PRIMARY KEY AUTO_INCREMENT,"
					+ "teacher_name VARCHAR(45) NOT NULL," + "teacher_phone BIGINT ," + "teacher_salary DOUBLE)";

			pstmt = conn.prepareStatement(query);
			pstmt.execute();
			System.out.println("Table created successfully");
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

//-------------CREATE TABLE END-------------
//-------------INSERT TABLE END-------------
	public static void insertTable(String name, long phone, double salary) {
		try {
			String query = "INSERT INTO teachers (teacher_name,teacher_phone,teacher_salary) 	VALUES(?,?,?)";
//				String query1="INSERT INTO teachers SET teacher_name=?,teacher_phone=?,teacher_salary=?";
			pstmt = conn.prepareStatement(query);

			pstmt.setString(1, name);
			pstmt.setLong(2, phone);
			pstmt.setDouble(3, salary);

			int result = pstmt.executeUpdate();

			if (result > 0) {
				System.out.println("Values insert successfully");
			}

		} catch (Exception e) {
			e.printStackTrace();

		}

	}
//		

//		RETRIVE TABLE
	public static void readTeachers() {
		try {
			String query = "SELECT * FROM teachers";
			pstmt = conn.prepareStatement(query);
			rs = pstmt.executeQuery();
			while (rs.next()) {
				System.out.println(
						rs.getInt(1) + " " + rs.getString(2) + " " + rs.getLong(3) + " " + rs.getDouble(4) + " ");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

//END
//----------UPDATE TABLE
	public static void updateTable(int id, long phone, double salary) {
		try {

			String query = "UPDATE  teachers SET teacher_phone=?,teacher_salary=? WHERE teacher_id=?";
			pstmt = conn.prepareStatement(query);

			pstmt.setLong(2, phone);
			pstmt.setDouble(3, salary);
			pstmt.setInt(1, id);

			int result = pstmt.executeUpdate();

			if (result > 0) {
				System.out.println("Values update successfully");
			} else {
				System.out.println("No record found to update");
			}

		} catch (Exception e) {
			e.printStackTrace();

		}

	}
	//----------UPDATE TABLE END
	//--------------------- DELETE

	public static void deleteTable(int id) {
		try {

			String query = "DELETE  FROM  teachers WHERE teacher_id=?";
			pstmt = conn.prepareStatement(query);

			pstmt.setInt(1, id);

			int result = pstmt.executeUpdate();

			if (result > 0) {
				System.out.println("Record Delete successfully");
			} else {
				System.out.println("No record found to Delete");
			}

		} catch (Exception e) {
			e.printStackTrace();

		}

	}
	//----------------DELETE CLOSE

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		try {
			// load driver
			Class.forName(DRIVER);

			// create connection
			conn = DriverManager.getConnection(URL, USER, PASS_WORD);
			System.out.println("Database connected Successfully");
			boolean loop=true;
			while(loop) {
				System.out.println("---------------------MENU------------\n");
				System.out.println("1.INSERT");
				System.out.println("2.VIEW");
				System.out.println("3.UPDATE");
				System.out.println("4.DELETE");
				System.out.println("5.EXIT \n");
				
				System.out.println("Enter your choice");
				int c=sc.nextInt();
				
				switch (c) {
				case 1: 
					System.out.println("Enter name");
					String name=sc.next();
					System.out.println("Enter phone");
					long phone=sc.nextLong();
					System.out.println("Enter salary");
					double salary=sc.nextDouble();
					insertTable(name, phone, salary);
					break;
				case 2:
					readTeachers();
					break;
					
				case 3:
					System.out.println("Enter the id of teacher updated");
					int id=sc.nextInt();
					System.out.println("Enter the phone number");
					long phoneUp=sc.nextLong();
					System.out.println("Enter the salary");
					double sala=sc.nextDouble();
					
					updateTable(id, phoneUp, sala);
					break;
					
				case 4:
					System.out.println("Enter the id of teacher Deleted");
					int tId=sc.nextInt();
					deleteTable(tId);
					break;
				case 5:
					System.out.println("Exit");
					loop=false;
					break;
					
					default:
						System.out.println("Invalid choice");
					
					
				}
				
				
			}
			

		} catch (Exception e) {
			e.printStackTrace();

		}
		sc.close();
	}

}
