package testarr;
import java.util.Scanner;

public class Test1 {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Size of Array : ");
		
		int[] data = new int[sc.nextInt()];
		
	
		for(int i = 0 ; i<data.length; i++) {
			
			System.out.println("Enter Element : " + (i+1));
			data[i] = sc.nextInt();
		}
		
		for(int d : data) {
			System.out.println(d);
		}
		
		
		
		sc.close();
	}
	
}
