package com.lib1;

import java.sql.*;
import java.util.Scanner;

public class liboperation{
	Connection con;
	void insertData() throws
	ClassNotFoundException,
	SQLException{		
		Class.forName("com.mysql.cj.jdbc.Driver");
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/libraryManagement","root","root");
		
		String insertquery ="insert into student1 values(?,?,?,?,?,?,?,?)";
		PreparedStatement ps = con.prepareStatement(insertquery);
		
		Scanner sc = new
				Scanner(System.in);
		System.out.println("Enter prn No:");
		int std_prn =sc.nextInt();
		
		System.out.print("Enter student Name:");
		String std_name = sc.next();
		
		System.out.print("Enter student Email:");
		String std_email = sc.next();
		
		System.out.print("Enter Phone Number:");
		long std_phone = sc.nextLong();
		
		System.out.print("Enter student Address:");
        String std_Address=sc.next();
		
        System.out.print("Enter date of issue:");
		String doi = sc.next();
		
		System.out.print("Enter date of return");
		String dor = sc.next();
		
		System.out.print("Enter book number:");
		int bn = sc.nextInt();
		
		ps.setInt(1, std_prn);
		ps.setString(2, std_name);
		ps.setString(3, std_email);
		ps.setLong(4, std_phone);
		ps.setString(5,std_Address);
		ps.setString(6,doi);
		ps.setString(7,dor);
		ps.setInt(8,bn);
		ps.executeUpdate();// use executeUpdate for insert/update/delete
		System.out.println("Data inserted successfully!");
		
		con.close();
		
		
	}
	void selectdata() {
		System.out.println("Inside Select Method");
		
	}
	void updatedata() {
		System.out.println("Inside Update Methed");
	}
	void deletedata() {
		System.out.println("Inside Delete Method");
	}
	
	
	}
