package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class PreparedStatements {
	static final String DRIVER="com.mysql.cj.jdbc.Driver";
	static final String URL="jdbc:mysql://localhost:3306/luminar_july";
	static final String USER="root";
	static final String PASS_WORD="ranju@1122";
	
	static Connection conn=null;
	static PreparedStatement pstmt=null;
	static ResultSet rs=null;
	//TABLE CREATE
	
	public static void createVehicleTable() {
		try {
			String query="create table vehicles("
		+"vehicle_id INT PRIMARY KEY AUTO_INCREMENT,"
		+ "vehicle_make VARCHAR(45) NOT NULL,"
		+ "vehicle_model VARCHAR(45) ,"
		+ "vehicle_price double,"
		+ "vehicle_year INT)";
		
			pstmt=conn.prepareStatement(query);
			pstmt.execute();
			System.out.println("Table created successfully");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
//TABLE INSERT
	public static void create(String vMake,String vModel,double vPrice,int vYear) {
		try {
			String query="INSERT INTO vehicles (vehicle_make,vehicle_model,vehicle_price,vehicle_year)"
					+"VALUES ('"+vMake+"','"+vModel+"',"+vPrice+","+vYear+")";
			pstmt=conn.prepareStatement(query);
			int result=pstmt.executeUpdate();
			if(result>0) {
				System.out.println("Vehicle insert successfully");
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
//TABLE SELECT
	
	public static void readVehicle() {
		try {
			String query="SELECT * FROM vehicles";
			pstmt=conn.prepareStatement(query);
			rs=pstmt.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getInt(1)+" "
						+rs.getString(2)+" "
						+rs.getString(3)+" "
						+rs.getDouble(4)+" "
						+rs.getInt(5)+" ");
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
			
		}
	
	
	//RETRIVE BY ID
	
	public static void retrive(int vehicleId) {
		try {
			String query="SELECT * FROM vehicles WHERE vehicle_id= "+vehicleId;
			pstmt=conn.prepareStatement(query);
			rs=pstmt.executeQuery();
			if(rs.next()) {
				System.out.println(rs.getInt(1)+" "
						+rs.getString(2)+" "
						+rs.getString(3)+" "
						+rs.getDouble(4)+" "
						+rs.getInt(5)+" ");
			
		} else {
		System.out.println("Vehicle not found");	
		}
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
		//UPDATE
		
		public static void updateVehicleInfo(int vehicleId,String vModel,double vPrice) {
			System.out.println("Inside update method");
			try {
				String query="UPDATE vehicles SET vehicle_model='"+vModel+"',vehicle_price="+vPrice+" WHERE vehicle_id= "+vehicleId;
				pstmt=conn.prepareStatement(query);
				int result=pstmt.executeUpdate();
				if(result>0) {
					System.out.println("Vehicle update successfully");
				}
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		
	//DELETE
		
		public static void deleteVehicleInfo(int vehicleId) {
			System.out.println("Inside delete method");
			try {
				String query="DELETE FROM vehicles  WHERE vehicle_id= "+vehicleId;
				pstmt=conn.prepareStatement(query);
				int result=pstmt.executeUpdate();
				if(result>0) {
					System.out.println("Vehicle delete successfully");
				}
				
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
	

	public static void main(String[] args) {
	try {
		//load driver
		Class.forName(DRIVER);
		
		//create connection
		conn=DriverManager.getConnection(URL,USER,PASS_WORD);
		System.out.println("Database connected Successfully");
		
		//create table
//		createVehicleTable();
		
		//insert values
//		create("Maruti", "Swift Dzire", 1200000, 2025);
//		create("Toyota", "Fortuner", 3200000, 2024);
//		create("Hyundai", "Creta", 1800000, 2025);
		
		System.out.println(" ");
		//read all vehicles
//		readVehicle();
//		System.out.println(" ");
		//read one vehicle
//		retrive(1);
		//update
//		updateVehicleInfo(4, "Eeco", 500000);
//		updateVehicleInfo(5, "Land Cruiser", 7500000);
//		updateVehicleInfo(6, "i20", 1800000);
//		System.out.println(" ");
		//read all vehicles
		readVehicle();
		System.out.println(" ");
		//delete
		deleteVehicleInfo(7);
		deleteVehicleInfo(8);
		deleteVehicleInfo(9);
		System.out.println(" ");
		
		readVehicle();
	} catch (Exception e) {
	}
		
		
				
	}

}
