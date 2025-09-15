package com.app.fruits;
	
	public class Apple extends Fruit
	{
		public Apple(String name, double weight) {
			super(name,weight);
		}
		
	@Override	
	public String taste() {
		
		return "sweet n sour ";
		
	}
	
	public String tostring() {
		
		return super.toString();
	}
}

