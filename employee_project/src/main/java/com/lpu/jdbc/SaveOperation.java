package com.lpu.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class SaveOperation {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/lpu";
        String user = "root";
        String pass = "TanmoyPass4";

        try {
            // optional but safe
            Class.forName("com.mysql.cj.jdbc.Driver");

            Connection con = DriverManager.getConnection(url, user, pass);
            System.out.println("MySQL Connected Successfully!");
            System.out.println(con);
            	// 3rd create statement
         			Statement stm = con.createStatement();
         			
         			// 4th execute query
         			stm.execute("insert into student values(6, 'Raju', 8927412892, 79.5)");
         			System.out.println("Executed");
         			
         			
         			// 5th close connection
         			con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
