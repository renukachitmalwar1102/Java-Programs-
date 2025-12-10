class ThreeDpoint extends Point1 {
  private double z;
  
public ThreeDpoint(){
super();
 this.z= 0.0;}

 public ThreeDpoint( double a ,double b, double c){
 super(a,b);
this.z =c ;}

 public void setZ(double c){
 this.z = c;}
 
public double getZ(){
 return this.z;}

public void display(){
 System.out.println ("The three dimensional point is : ( " + getX() + "," +getY()+ ","+ getZ()+ " )");}
}//end of class
  