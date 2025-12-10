import java.util.Scanner; //Inheritance 
 class Circle{  //Parentclass
   private double radius;
    
    public Circle(){
     this.radius =0.0 ;}
  
    public Circle( double r ){
     this.radius = r;
      }
   
    public double getRadius(){
     return this.radius;}

    public void setRadius( double r){
     this.radius = r;}
      
   public double getArea (){
    return Math.PI* this.radius* this.radius ;}
} //end of class 

class Cylinder extends Circle{ // Childclass
  private double height;

  public Cylinder(){
   super();
   this.height=0.0;
}
 
  public Cylinder( double r, double h ){
   super(r);  //call the constructor of base class 
             // super() always first line of constructor 
   this.height = h;}

  public double getHeight(){
 return this.height;}
  public void setHeight( double h){
   this. height=h;}

 public double getVolume(){
   return getArea()* this.height;}

} //end of class 


public class TestCylinder{
 public static void main (String[] args){
  Cylinder C1 = new Cylinder(3.5, 8.5);
    System.out.println("The radius of cylinder is : " + C1.getRadius());
      System.out.println("The height of cylinder is :  "+ C1.getHeight());
  
  System.out.println("Volume is "+ C1.getVolume());
}//end of main
}//end of class 
    