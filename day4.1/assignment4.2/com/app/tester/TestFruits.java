package com.app.tester;
import com.app.fruits.*;
import java.util.Scanner;

public class TestFruits {

	public static void main(String[] args) {
		
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Name &weight of the Fruit : ");
		
		Apple apple1 = new Apple(sc.next(), sc.nextDouble());
		
		System.out.println(apple1.taste());
		
		System.out.println(apple1.tostring());
		
		Mango m1 = new Mango(sc.next(), sc.nextDouble());
		
		System.out.println(m1.taste());
		
		System.out.println(m1.toString());
		
		
		
		sc.close();
	}

}
