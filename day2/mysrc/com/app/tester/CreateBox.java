package com.app.tester;

import java.util.Scanner;
import com.app.core.Box;

class CreateBox
{
	public static void main(String[] args)
	{
		System.out.println("Enter Box Dimesions : w d h & color");
		Scanner sc = new Scanner(System.in);

		Box box1 = new Box(sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.next());

		Box box2 = new Box(sc.nextDouble(), sc.nextDouble(), sc.nextDouble(), sc.next());

		//System.out.println(box1.getBoxDimensions());

		//System.out.println("Volume : " +box1.computeBoxVolume());

	       // if(box1.checkEquality(box2))
		//{
		//	System.out.println("Boxes are Same");
		//}
		//else
		//{
		//	System.out.println("Boxes are Different");
		//}

		//System.out.println("Enter off-set Dimensions From Box1  : width-offset depth-offset height-offset");

		//Box newBox = box1.getNewBox(sc.nextDouble(), sc.nextDouble(), sc.nextDouble());

		//System.out.println(newBox.getBoxDimensions());

		if(box1.computeBoxVolume()> box2.computeBoxVolume())
		{
			System.out.println(box1.getBoxColor());
		
		}
		else
		{
			System.out.println(box2.getBoxColor());
		}
		
	}

}