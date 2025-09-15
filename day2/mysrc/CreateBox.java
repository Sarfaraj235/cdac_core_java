import java.util.Scanner;

class CreateBox
{
 public static void main(String[] args)
 {
  Scanner sc = new Scanner(System.in);
  System.out.println("Enter The Dimensions : ");

  Box box1;  //class reference variable but not an object

  box1 = new Box(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());  //1 obj is created
  System.out.println(box1.displayBoxDimensions());
  System.out.println("Volume : " + box1.getCompute());
  
  Box box2; // class ref var
  box2 = new Box(10,20,30);  //new object of the box class will be created in the heap
  System.out.println(box2.displayBoxDimensions());

  Box box3;
  box3 = box2;
  System.out.println(box3.displayBoxDimensions());

  box2 = box3 = null;
  System.out.println(box3.displayBoxDimensions());
 }

}
