package com.app.geometry;
import java.lang.Math;

public class Point2D
 {
  private int x;
  private int y;

  public Point2D(int x, int y)
  {
    this.x = x;
    this.y = y;

  }
  public String getDetails()
  {
   return "x & y Co-ordinates : " + x + " " + y; 
  }
  public boolean isEqual(Point2D p2)
  {
   if(x == p2.x && y == p2.y) return true;
   else return false;

  }
  public double calculateDistance(Point2D p2)
  {
     
   return Math.sqrt(Math.pow(p2.x-x, 2) + Math.pow(p2.y-y, 2));

  }


 }