package com.app.tester;

import com.app.core.Box;
import java.util.Scanner;

class TestBoxFunctionality{
 
 public static void main(String[] args)
 {
    Scanner sc = new Scanner(System.in);
 // Box cube;
 // System.out.println("Enter Side of the Cube : ");
 // cube = new Box(sc.nextDouble());

 // System.out.println(cube.displayBoxDimensions());

   Box box1;
   Box box2;
   System.out.println("Enter The Dimensions & color Of Box1 : ");
   box1 = new Box(sc.nextDouble(),sc.nextDouble(),sc.nextDouble(), sc.next());

  // System.out.println("Enter The Offset Dimensions  Of Box1 : ");
  // Box newBox = box1.createNewBox(sc.nextDouble(),sc.nextDouble(),sc.nextDouble());
    System.out.println("Enter The Dimensions & color Of Box2 : ");
    box2 = new Box(sc.nextDouble(),sc.nextDouble(),sc.nextDouble(),sc.next());
  
  //boolean status = box1.checkEquality(box2);
  double box1Volume = box1.getCompute();
  double box2Volume = box2.getCompute();
  if(box1Volume>box2Volume) System.out.println(box1.displayBoxDimensions());
  else System.out.println(box2.displayBoxDimensions());

 }



}