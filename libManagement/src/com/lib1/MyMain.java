package com.lib1;           

import java.sql.SQLException;
//import java.sql.SQLException;
import java.util.Scanner;

public class MyMain {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {//throws ClassNotFoundException, SQLException {
		try (Scanner sc = new Scanner(System.in)) {
			liboperation b = new liboperation();
			int choice;
			do {
				System.out.println("\n0.Exit");
				System.out.println("1. Insert Data");
				System.out.println("2. Select Data");
				System.out.println("3. Update Data");
				System.out.println("4. Delete Data");
				System.out.println("Enter your choice:");
				choice = sc.nextInt();

				switch (choice) {
				case 0:
					System.out.println("Exiting...");
					break;
				case 1:
					b. insertData();// call method through object
					break;
				case 2:
				b.selectdata();
					break;
				case 3:
					b.updatedata();
					break;
				case 4:
					b.deletedata();
					break;

				default:
					System.out.println("Invalid choice!");

				}

			} while (choice != 0);
		}
	}
}