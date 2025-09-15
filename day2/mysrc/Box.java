class Box
{
 private double width, height, depth;

 Box(double w, double h, double d)
 {
    width = w;
    height = h;
    this.depth = d;
   
 }
 String displayBoxDimensions()
 {
    return "Box Dimensions : " + width + height + this.depth;  
 }
 double getCompute()
 {
    return width * height * depth;
 }

}

