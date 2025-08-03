package com.solidprinciple.ocp.good;

public class Main {
 public static void main (String [] args) {
	 Circle circle = new Circle(20);
	 Rectangle rectangle = new Rectangle(20, 40);
	 
	 System.out.println(circle.CalculateShape());
	 System.out.println(rectangle.CalculateShape());
 }
}
