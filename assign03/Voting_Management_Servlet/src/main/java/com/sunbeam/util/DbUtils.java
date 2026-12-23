package com.sunbeam.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DbUtils {
	private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";
	private static final String DB_URL = "jdbc:mysql://localhost:3306/test";
	private static final String DB_USER = "root";
	private static final String DB_PASSWD = "himanshu28";

	static {
		try {
			Class.forName(DB_DRIVER);
		} catch (Exception e) {
			e.printStackTrace();
			System.exit(1);
		}
	}
	
	public static Connection getConnection() throws Exception {
		Connection connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWD);
		return connection;
		
	}

}
