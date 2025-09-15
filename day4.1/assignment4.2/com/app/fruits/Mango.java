package com.app.fruits;

public class Mango extends Fruit{
	
	public Mango(String name, double weight) {
		super(name,weight);
	}
	
	@Override
	public String taste() {
		return "Sweet";
	}
	
	public String tostring() {
		
		return super.toString();
	}
}
