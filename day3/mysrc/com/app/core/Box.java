package com.app.core;

public class Box
{
 private double width, height, depth;
 private String color;
 
 public Box(double w, double h, double d, String c)
 {
    width = w;
    height = h;
    this.depth = d; 
    color = c; 
 }
 //Box(double side)
 //{
  //  this(side, side, side);
 //}

public String displayBoxDimensions()
 {
    return "color of the Box Is  : " + color;  
 }
public double getCompute()
 {
    return width * height * depth;
 }

 /* boolean checkEquality(Box anotherBox)
 {   
   return this.width == anotherBox.width && this.height == anotherBox.height && this.depth == anotherBox.depth;
 }
 Box createNewBox(double width_offset, double height_offset, double depth_offset)
 {
  double newWidth = width + width_offset;
  double newHeight = height + height_offset;
  double newDepth = depth + depth_offset;
  
  return new Box(newWidth, newHeight, newDepth);
 } 
 */
}

