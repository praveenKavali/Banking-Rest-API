package com.praveen.BankProject;

import java.util.ArrayList;

public class BankOperations {
	DataBase data = new DataBase();
	
	public ArrayList<BankData> viewAccount(){
		// by using this method we can find entire data in the table of AccountsData.
		 String query = "select * from AccountsData;";  
		 //this query is used to select all data from entire table and return it as arrayList
		return data.start(query);
	}
	
	public BankData viewAccount(int num) {
		//by providing account number we can find data about specific person account
		String query = "select * from AccountsData where AccountId =" + num +";";
		//here we this query to select all data from account number where number is provided by user
		if(data.start(query).isEmpty()) {
			return new BankData();
		}
		BankData b = new BankData();
		b.setId(data.start(query).get(0).getId());
		b.setName(data.start(query).get(0).getName());
		b.setBalance(data.start(query).get(0).getBalance());
		
		return b;
	}
	
	public BankData createAccount(BankData data) {
		//by providing name and balance, we can create new account
		if(data.getName().equals("")|| data.getBalance()<0) {
			return new BankData();
		}
		String query = "insert into AccountsData(Name, Balance) values(?, ?);";
		/*
		 * this query is used to insert data into an existing table here the (?)
		 * questions marks values is set in DataBase class
		 */
		return this.data.startUp(data, query);
		
	}
	
	public BankData updateAccount(int num, BankData data) {
		//first we have give an account number then enter the values we want to alter
		String query = "update AccountsData set Name = ?, Balance = ? where AccountId = " + num + ";";
		return this.data.startUp(data, query);
	}
	
	public void deleteAccount(int num) {
		//by entering account number we can delete an existing account
		String query = "delete AccountsData where AccountId = " + num + ";";
		data.delete(query);
	}

}
