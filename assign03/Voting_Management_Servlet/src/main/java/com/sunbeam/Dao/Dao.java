package com.sunbeam.Dao;

import java.sql.Connection;

import com.sunbeam.util.DbUtils;

public class Dao implements AutoCloseable {
	protected Connection con;
	
	public Dao() throws Exception {
		// create new connection
		con = DbUtils.getConnection();
	}
	
	@Override
	public void close() throws Exception {
		// close the connection
		if(con != null)
			con.close();
	}
}

