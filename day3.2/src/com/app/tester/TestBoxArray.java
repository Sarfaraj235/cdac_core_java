package com.app.tester;
import com.app.core.Box;
import java.util.Scanner;

public class TestBoxArray {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter how many Boxes : ");
		
		Box[] boxes = new Box[sc.nextInt()];
		
		for(Box b : boxes) {
			System.out.println(b);
		}
		
		for(int i = 0; i<boxes.length; i++) {
			System.out.println("Enter Box "+(i+1) +" Dimensions : ");
			boxes[i] = new Box(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
		}
		
		for(Box b : boxes) {
			System.out.println(b.displayBoxDimensions());
			System.out.println("Volume "+ b.getCompute());
		}
		
		
		sc.close();
	}
	
	
}
