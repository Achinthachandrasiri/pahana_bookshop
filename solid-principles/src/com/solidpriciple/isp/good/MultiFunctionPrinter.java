package com.solidpriciple.isp.good;

public class MultiFunctionPrinter implements printer , scan , fax {

	@Override
	public void Fax(Document doc) {
		// TODO Auto-generated method stub
		System.out.println("MultiFunctionPrinter With Fax" + doc);
		
	}

	@Override
	public void Scan(Document doc) {
		// TODO Auto-generated method stub
		System.out.println("MultiFunctionPrinter With Scan"  + doc);

		
	}

	@Override
	public void print(Document doc) {
		// TODO Auto-generated method stub
		System.out.println("MultiFunctionPrinter With Print"  + doc);

		
	}

}
