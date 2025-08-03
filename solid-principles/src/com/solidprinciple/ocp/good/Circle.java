package com.solidprinciple.ocp.good;

public class Circle implements Shape{
	
	
	public double getRadius() {
		return radius;
	}

	public void setRadius(double radius) {
		this.radius = radius;
	}

	double radius;


  public Circle(double radius) {
	
		this.radius = radius;
	}
  
  @Override
public double CalculateShape() {
	// TODO Auto-generated method stub
	return Math.PI*radius*radius;
}
	 
	 



}
