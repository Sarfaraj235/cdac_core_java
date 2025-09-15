package com.app.fruits;

public class Orange extends Fruit{
	public Orange(String name, double weight) {
		super(name,weight);
	}
	
	@Override
	public String taste() {
		return "Sour";
	}
	
	public String tostring() {
		
		return super.toString();
	}
}
