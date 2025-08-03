package com.solidprinciple.srp.bad;

public class Main {
  public static void main(String[] args) {
	  
	  Invoice invoice = new Invoice("1" , 5000.00);
	  double amount =invoice.calculateTotal();
	  System.out.println("Total Amount " + amount);
	  
	  invoice.printInvoice();
	  invoice.saveToDatabase();
	
}
}
