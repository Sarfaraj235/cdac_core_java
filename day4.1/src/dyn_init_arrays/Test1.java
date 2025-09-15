package dyn_init_arrays;
import java.util.Arrays;

public class Test1 {

	public static void main(String[] args) {
			int[] inits = {10,20,30,40};
			
			for(int i : inits) {
				System.out.println(i);
			}
			int[] inits2= new int[]{50,600,30,40};
			
			for(int i : inits2) {
				System.out.println(i);
			}
			int no = 100;
			double data[] [] = new double[3][4];
			
			for(int i = 0; i<data.length; i++) {
				for(int j= 0; j<data[i].length; j++) {
					data[i][j] = no;
					no++;
				}
			}
			System.out.println(Arrays.deepToString(data));

			show();
	}
	public static void show() {
		System.out.println("in static method");
		Test1 t = new Test1();
		t.test();
	}
	public void test() {
		System.out.println("in instance method");
	
	}

}
