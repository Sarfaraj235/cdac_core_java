package coma.app.tester;
import java.util.Scanner;
import com.app.geometry.Point2D;

public class TestPointer {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
	
		System.out.println("Enter x & y co-ordinates of Point 1 : ");
	
		Point2D p1 = new Point2D(sc.nextInt(), sc.nextInt());
		
		System.out.println("Enter x & y co-ordinates of Point 2 : ");
		
		Point2D p2 = new Point2D(sc.nextInt(), sc.nextInt());
		
		System.out.println("point 1 : " + p1.getDetails());
		
		System.out.println("point 2 : " + p2.getDetails());
		
		
		if(p1.isEqual(p2)){
			System.out.println("Same");
		}
		else{
			System.out.println("Different");
		}
		
		System.out.println("Distance : " + p1.getDistance(p2));
		sc.close();
	}
	
	
}
