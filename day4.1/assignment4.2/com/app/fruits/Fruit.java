package com.app.fruits;

public class Fruit {
	
	private String name;
	private double weight;
	
	public Fruit(String name, double weight) {
		this.name = name;
		this.weight = weight;
	}
	
	public String taste() {
		return "no specific taste";
	}
	
	public String toString() {
		
		return " name " + name + " weight " + weight;
	}
	
}
