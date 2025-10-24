package com.praveen.BankProject;



import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class BankData {
	
	//here we create three elements as following
	private int AccountId;
	private String name;
	private double balance;
	
	//we create getters and setters
	@XmlElement
	public int getId() {
		return AccountId;
	}
	@XmlElement
	public String getName() {
		return name;
	}
	@XmlElement
	public double getBalance() {
		return balance;
	}
	
	public void setId(int id) {
		this.AccountId = id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "BankData [AccountNumber=" + AccountId + ", name=" + name + ", balance=" + balance + "]";
	}
	
	

}
