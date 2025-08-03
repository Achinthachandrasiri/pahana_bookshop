package com.solidpriciple.lsp.good;

public class CashPayment implements paymentMethod {
    double amount;
	@Override
	public void PaymentMethod() {
	    System.out.println("Processing cash payment of $" + amount);
		
	}

}
