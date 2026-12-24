package com.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConn {
	private static Connection conn=null;
	
	public static Connection getConnection () {
		String url="jdbc:oracle:thin:@220.76.176.31:1521:ocp";
		String user="CHANGE_ME";
		String pwd="CHANGE_ME";
		
		if(conn==null) {
			try {
				Class.forName("oracle.jdbc.driver.OracleDriver");
				conn=DriverManager.getConnection(url,user,pwd);
			} catch (Exception e) {
				System.out.println(e.toString());
			}
		}
		return conn;
	}
	
	public static void close() {
		if(conn==null)
			return;
		
		try {
			if(!conn.isClosed())
				conn.close();
		} catch (Exception e) {
			System.out.println(e.toString());
		}
		
		conn=null;
	}
	
}
