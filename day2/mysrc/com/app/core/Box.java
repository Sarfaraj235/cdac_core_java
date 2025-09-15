package com.app.core;

public class Box
{
	private double width, depth, height;
	private String color;

	public Box(double w , double d, double h, String c)
	{
		this.width = w;
		this.depth = d;
		this.height = h;
		this.color = c;
		
	}
	
	//public Box(double side)
	//{
	//	this(side, side, side);
		
	//}
	public String getBoxDimensions()
	{
		return "Box Details : " + "width "+width + " depth " + depth + " height " +height;
	
	}

	public double computeBoxVolume()
	{
		return width * depth * height;
	}
	
	public boolean checkEquality(Box b2)
	{
		if(this.width == b2.width && depth == b2.depth && height == b2.height)
		{
			return true;
		}
		else return false;

	}
	
	//public Box getNewBox(double w, double d , double h)
	//{
	//	Box newBox;
	//	
	//	w = width + w;
	//	d = depth + d;
	//	h = height + h;
	//	
	//	return newBox = new Box(w,d,h);
	//	
	//}
	public String getBoxColor()
	{
		return color;
	}
	
}