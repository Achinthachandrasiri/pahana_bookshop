package com.solidpriciple.srp.good;

public class Invoice {
	
	private String Id;
	public String getId() {
		return Id;
	}

	public void setId(String id) {
		Id = id;
	}

	public double getAmount() {
		return Amount;
	}

	public void setAmount(double amount) {
		Amount = amount;
	}

	private double Amount;
	
	
	public Invoice () {
		
	}
	
	public Invoice (String ID , double amount) {
		this.Id = ID;
		this.Amount = amount;
		
	}
	
	public double CalavulateTotal () {
		return Amount * 1.2 ;
	}
	
	
	
	
	

}
