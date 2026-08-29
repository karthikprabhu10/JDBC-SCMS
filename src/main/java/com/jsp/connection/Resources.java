package com.jsp.connection;

import com.zaxxer.hikari.HikariDataSource;

public class Resources {
	private static HikariDataSource datasource;
	
	static {
		datasource = new HikariDataSource();
		datasource.setJdbcUrl("jdbc:postgresql://localhost:5432/studentdb?user=postgres&password=root");
		
		datasource.setMaximumPoolSize(10);
		datasource.setMinimumIdle(3);
		datasource.setIdleTimeout(1000*1*60);
		
	}

	public static HikariDataSource getDatasource() {
		return datasource;
	}
	
	
	
}
