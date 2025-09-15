package static_test;

public class Test1 {
	public static int testdata;
	int i;
	static {
	    System.out.println("in static block 1");
		testdata = 100;
	}
	Test1(int i){
		this.i = i;
		System.out.println("in constructor");
	}

//	public static void main(String[] args) {
//		
//		Test1 t = new Test1(10);
//		
//		System.out.println("in main " + t.i);
//		
//		
//		
//		
//	}
	 static{
		System.out.println("in static block 2");
		
	}
	{
		System.out.println("in instance method");

    }
}

