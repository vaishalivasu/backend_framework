package com.dataSimulation.genericUtilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class DataBaseUtility {
	static FileUtility flib = new FileUtility();
	static ResultSet result = null;
	static Connection con;

	public void getDbConnection1(String url, String username, String password) throws SQLException {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			con = DriverManager.getConnection(url, username, password);
		} catch (Exception e) {
		}
	}

	public void getDbConnection() throws Throwable {
		try {
			Driver driver = new Driver();
			DriverManager.registerDriver(driver);
			con = DriverManager.getConnection(flib.getDataFromPropertyFile("DBUrl"),
					flib.getDataFromPropertyFile("DB_Username"), flib.getDataFromPropertyFile("DB_Password"));
		} catch (Exception e) {
		}
	}

	public void closeDbConnection() throws SQLException {
		try {
			con.close();
		} catch (Exception e) {
		}
	}

	public ResultSet executeSelectQuery(String query) throws SQLException {

		try {
			Statement s = con.createStatement();
			result = s.executeQuery(query);
		} catch (Exception e) {
		}
		return result;
	}

	public int executeNonSelectQuery(String query) throws SQLException {
		int result = 0;
		try {
			Statement s = con.createStatement();
			result = s.executeUpdate(query);
		} catch (Exception e) {
		}
		return result;
	}

	public boolean executeQueryVerifyAndGetData(String query, int columnIndex, String expectedData)
			throws SQLException {
		boolean flag = false;
		result = con.createStatement().executeQuery(query);
		while (result.next()) {
			if (result.getString(columnIndex).equals(expectedData)) {
				flag = true;
				break;
			}
		}
		if (flag) {
			System.out.println(expectedData + "===>data verified in data base table");
			return true;
		} else {
			System.out.println(expectedData + "===>data verified in data base table");
			return false;
		}
	}

}