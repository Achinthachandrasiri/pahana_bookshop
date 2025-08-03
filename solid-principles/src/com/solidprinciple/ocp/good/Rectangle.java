package com.solidprinciple.ocp.good;

public class Rectangle implements Shape {
	
	double length;
    public double getLength() {
		return length;
	}



	public void setLength(double length) {
		this.length = length;
	}



	public double getWidth() {
		return width;
	}



	public void setWidth(double width) {
		this.width = width;
	}



	double width;
    
    

	public Rectangle(double length, double width) {
		this.length = length;
		this.width = width;
	}



	@Override
	public double CalculateShape() {
		// TODO Auto-generated method stub
		return length*width;
	}

}
