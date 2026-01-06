package com.rau.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbConnection {
	  private static final String URL="jdbc:mysql://localhost:3306/fooddaodatabase";
	  private static final  String USER="root";
	  private static final String PASSWORD="Raushan@123";
	  private static Connection  connection;

  public static Connection getConnection(){

			try {
				Class.forName("com.mysql.cj.jdbc.Driver");
				connection=DriverManager.getConnection(URL,USER,PASSWORD);

			} catch (ClassNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			return connection;
  }
}
