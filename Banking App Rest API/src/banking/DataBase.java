package com.praveen.BankProject;

import java.util.ArrayList;
import java.util.Properties;
import java.io.InputStream;
import java.sql.*;

public class DataBase {

	public ArrayList<BankData> start(String c) {
		ArrayList<BankData> data = new ArrayList<>();
		//first we create a arraylist with DataBase as perameter

		Properties pro = new Properties();
		String path = "com/praveen/BankProject/Data";
		//this path is the location of the url,username and password
		try(InputStream fs = DataBase.class.getClassLoader().getResourceAsStream(path)){
			//here we get file as input stream
			pro.load(fs);
			/*
			 * here we load the stream then assign the values in the file to three strings
			 * by doing this we can secure the password and username
			 */
			String url = pro.getProperty("url");
			String username = pro.getProperty("username");
			String password = pro.getProperty("password");
			//load the driver
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			//create a connection with the database
			Connection con = DriverManager.getConnection(url, username, password);
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery(c);
			/*
			 * result will be save in result set we can go through them by using for loop
			 * if the database has no next line then loop will be terminated
			 */
			while(rs.next()) {
				BankData b = new BankData();
				/*
				 * here we set the result values to the new constructor then add the values to
				 * the arraylist
				 */
				b.setId(rs.getInt(1));
				b.setName(rs.getString(2));
				b.setBalance(rs.getDouble(3));
				data.add(b);
			}
			/*
			 * here we have to close the statememt, resultset and connection by doing this
			 * we can save code from memory leckage
			 */
			st.close();
			rs.close();
			con.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
		return data;
	}

	public BankData startUp(BankData data, String s) {
		Properties pro = new Properties();
		String path = "com/praveen/BankProject/Data";
		try(InputStream fs = DataBase.class.getClassLoader().getResourceAsStream(path)){
			pro.load(fs);
			String url = pro.getProperty("url");
			String username = pro.getProperty("username");
			String password = pro.getProperty("password");
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			Connection con = DriverManager.getConnection(url, username, password);
			//Here we use preparedStatent and pass the query as perameter
			PreparedStatement ps = con.prepareStatement(s, Statement.RETURN_GENERATED_KEYS);
			/*
			 * for first question mark we assign the BankData name and for second question
			 * mark we use BankData balance
			 */
			ps.setString(1, data.getName());
			ps.setDouble(2, data.getBalance());
			//here we execute the preparedStatement
			ps.execute();
			ResultSet rs = ps.getGeneratedKeys();
			if(rs.next()) {
				data.setId(rs.getInt(1));
			}
			rs.close();
			con.close();
			ps.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
		return data;
	}

	public void delete(String s) {
		Properties pro = new Properties();
		String path = "com/praveen/BankProject/Data";
		try(InputStream fs = DataBase.class.getClassLoader().getResourceAsStream(path)){
			pro.load(fs);
			String url = pro.getProperty("url");
			String username = pro.getProperty("username");
			String password = pro.getProperty("password");
			Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
			Connection con = DriverManager.getConnection(url, username, password);
			//Here we use preparedStatent and pass the query as perameter
			PreparedStatement ps = con.prepareStatement(s);
			ps.execute();
			con.close();
			ps.close();
		} catch(Exception e) {
			e.printStackTrace();
		}
	}
}
