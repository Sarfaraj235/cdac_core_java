package com.app.tester;
import com.app.geometry.Point2D;
import java.util.Scanner;
import static java.lang.System.*;

public class TestPointArray1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(in);
       
		out.println("Enter No Of Points To Create : ");
		
		Point2D[] points = new Point2D[sc.nextInt()];
		
		for(int i = 0; i<points.length; i++) {
			out.println("Enter x & y Co-ordinates for Point "+ (i+1));
			
			points[i] = new Point2D(sc.nextInt(), sc.nextInt());
			
		}
		
		out.println("Menu ");
		out.println("1. Display Co-ordinates Of Specific Point ");
		out.println("2. Display Co-ordinates Of All points");
		out.println("3. Display Distance between 2 Specified Points ");
		out.println("4. Exit");
		
		switch(sc.nextInt()) {
		
		case 1 :
			       out.println("Enter index of Point To Display x & y co-ordinates : ");
			       int i = sc.nextInt();
			       
			       if(i > points.length || i < 0) {
			    	   out.println("Error !!! , Please Enter Valid Index");
			       }
			       else { 
			    	   out.println(points[i].getDetails());
			       }
		           
			       break;
		
		case 2 :
					out.println("Displaying x & y co-ordinates of all specified points .....");
					
					for(Point2D p : points) {
						out.println(p.getDetails());
					}
					break;
				  
		case 3 :
					out.println("Enter indexes of 2 points to calculate distance between them : ");
					
					int p1Index = sc.nextInt();
					int p2Index = sc.nextInt();
					
					if(p1Index > points.length || p1Index <0 && p2Index > points.length || p2Index <0) {
						out.println("Error !!! , Please Enter Valid indexes ");
					}
					else {
						
						out.println("Distance : "+ points[p1Index].calculateDistance(points[p2Index]));
					}
					break;
					
		case 4 :
					out.println("Exit ");
					break;
					
		default : 
					out.println("Invalid Choice !!!");
					break;
		}
		
		
		sc.close();
		
	}

}
