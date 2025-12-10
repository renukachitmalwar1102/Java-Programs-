interface Shape{
public final static double PI = 3.14;
public double Area();}

class Circle implements Shape{
private double radius;


public Circle(double b){
this.radius= b;
}

@Override
public double Area(){
return (PI* this.radius * this.radius);}
}//end of class 

class Sphere implements Shape{
private double radius1;

public Sphere(double m){
this.radius1= m;}


public double Area(){
return (4*PI*this.radius1*this.radius1*this.radius1);}
}

public class Main_shape{
public static void main(String[] args){
Shape s ;
s= new Circle(3.5);
System.out.println("Area:" + s.Area());
s= new Sphere(7.0);
System.out.println("Area:" + s.Area());}
}

 


