package com.lpu.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class employee_operations {
			
	private static String url = "jdbc:mysql://localhost:3306/lpu";
	private static String user = "root";
	private static String pass = "TanmoyPass4";
	private static Connection con;
	static Scanner sc = new Scanner(System.in);
	static
	{
		try
		{
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(url, user, pass);
		}
		catch (ClassNotFoundException | SQLException e)
		{
			e.printStackTrace();
		}
	}
	
	public static void insertOperation()
	{
		try
		{
//			Statement stm = con.createStatement();
//			stm.execute("insert into employee values(1, 'Ansh', 50000.0, 'ansh123@gmail.com', 9823899923)");
			
			PreparedStatement ps = con.prepareStatement("insert into employee values(?, ?, ?, ?, ?)");
//			ps.setInt(1, 2);
//			ps.setString(2, "Shyam");
//			ps.setDouble(3, 30000.0);
//			ps.setString(4, "shyam123@gmail.com");
//			ps.setLong(5, 8999989898L);
//			Scanner sc = new Scanner(System.in);
			ps.setInt(1, sc.nextInt());
			ps.setString(2, "Shyam");
			ps.setDouble(3, 30000.0);
			ps.setString(4, "shyam123@gmail.com");
			ps.setLong(5, 8999989898L);
			ps.execute();
			//System.out.println("Insertion Done");
			System.out.println("Insertion Done");
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
	}
	
	public static void updateOperation()
	{
		try
		{
//			Statement stm = con.createStatement();
//			stm.execute("update employee set name = 'Anshul' where id = 1");
			PreparedStatement ps = con.prepareStatement("update employee set name = ? where id = ?");
			ps.setString(1, sc.nextLine());
			sc.nextLine();
			ps.setInt(2, sc.nextInt());
			ps.execute();
			System.out.println("Updation Done");
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
	}
	
	public static void deleteOperation()
	{
		try
		{
//			Statement stm = con.createStatement();
//			stm.execute("delete from employee where id = 1");
			PreparedStatement ps = con.prepareStatement("delete from employee wgere id = 1");
			ps.setInt(1, sc.nextInt());
			System.out.println("Deletion Done");
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
	}
		
	public static void closeConnection()
	{
		try {
			con.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	public static void FetchOperation() {
		try {
//			Statement stm = con.createStatement();
//			stm.execute("Select * from employee");
//			ResultSet res = stm.getResultSet();
			
			while(res.next())
			{
				System.out.print(res.getInt("id") + " ");
				System.out.print(res.getString("name") + " ");
				System.out.print(res.getDouble("sal") + " ");
				System.out.print(res.getString("email" ) + " ");
				System.out.print(res.getLong("phone") + " ");
				System.out.println("\nHello");
			}
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void findAllEmployee()
	{
		try
		{
			PreparedStatement ps = con.prepareStatement("select * from employee");
			ps.execute();
			
			ResultSet res = ps.getResultSet();

			while(res.next())
			{
				System.out.print(res.getInt("id") + " ");
				System.out.print(res.getString("name") + " ");
				System.out.print(res.getDouble("sal") + " ");
				System.out.print(res.getString("email") + " ");
				System.out.print(res.getLong("phone") + " ");
				System.out.println();
			}
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
	}
	
	public static void findById()
	{
		try
		{
			PreparedStatement ps = con.prepareStatement("select * from employee where id = ?");
			ps.setInt(1, sc.nextInt());
			ps.execute();
			
			ResultSet res = ps.getResultSet();
			while(res.next())
			{
				System.out.print(res.getInt("id") + " ");
				System.out.print(res.getString("name") + " ");
				System.out.print(res.getDouble("sal") + " ");
				System.out.print(res.getString("email") + " ");
				System.out.print(res.getLong("phone") + " ");
				System.out.println();
			}
		}
		catch (SQLException e)
		{
			e.printStackTrace();
		}
	}
	
	public static void main(String args[])
	{
		insertOperation();
//		updateOperation();
//		deleteOperation();
		FetchOperation();
	}
}