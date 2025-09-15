package com.app.core;

public class Faculty extends Person {
	private int yOfExperience;
	private String sme;
	
	public Faculty(String firstName, String lastName, int yoe, String sme) {
		super(firstName, lastName);
		
		this.yOfExperience = yoe;
		this.sme = sme;
		
	}
	
}
