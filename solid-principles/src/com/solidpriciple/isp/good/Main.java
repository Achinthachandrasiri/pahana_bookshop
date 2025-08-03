package com.solidpriciple.isp.good;

public class Main {
	public static void main (String[] args) {
		
		Document document = new Document("");
		
		simplePrinter printer = new simplePrinter();
		MultiFunctionPrinter functionPrinter = new MultiFunctionPrinter();
		
		printer.print(document);
		functionPrinter.print(document);
		functionPrinter.Scan(document);
		functionPrinter.Fax(document);
		
		
	
	}

}
