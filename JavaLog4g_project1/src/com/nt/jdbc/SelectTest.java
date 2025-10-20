package com.nt.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.apache.log4j.ConsoleAppender;
import org.apache.log4j.Level;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.apache.log4j.SimpleLayout;

public class SelectTest {
	private static Logger logger = Logger.getLogger(SelectTest.class);
    static {
    	PropertyConfigurator.configure("src/com/nt/commas/Log4j.properties");
		/*
		 * SimpleLayout sl=new SimpleLayout(); ConsoleAppender ca=new
		 * ConsoleAppender(sl); logger.addAppender(ca); logger.setLevel(Level.ERROR);
		 * logger.setLevel(Level.DEBUG);
		 */
    }
	public static void main(String[] args) {
		// Enablethe logging on the current class
		int count = 0;
		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
			logger.debug("jdbc driver class is loaded");
			Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl", "system", "tiger");
			logger.info("connection establish with databasesoftware");
			Statement st = con.createStatement();
			logger.debug("jdbc object is created");
			ResultSet rs = st.executeQuery("select * from emp");
			logger.debug("sql query is excuted");
			rs.setFetchSize(20);
			while (rs.next()) {
				System.out.println(rs.getString("empno") + "\t" + rs.getString("ENAMe") + "\t" + rs.getString("mgr"));
				count++;
			}
       logger.debug("resulset is procesed");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			logger.error("problem is loading jdbc driver");
			e.printStackTrace();
		} finally {
			System.out.println("record count:" + count);
		}

		logger.debug("jdbc driver class is loaded");
	}

}
