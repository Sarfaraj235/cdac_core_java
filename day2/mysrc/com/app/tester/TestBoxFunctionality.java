package com.app.tester;

import com.app.core.Box;
import java.util.Scanner;

class TestBoxFunctionality
{
	public static void main(String[] args)
	{
		System.out.println("Enter the Side of A Cube : ");
		Scanner sc = new Scanner(System.in);

		Box cube = new Box(sc.nextDouble());

		
	}
}