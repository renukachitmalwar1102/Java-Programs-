import java.util.Scanner;
public class Point{
 private int x;
private int y;
public static int cnt=0;

public Point(){
this.x=this.y=0;cnt++;}
public Point(int a){
this.x= this.y=a;
cnt++;}
public Point (int a, int b){
this.x=a;
this.y=b;
cnt++;}

public void showpoint(){
System.out.println(this.x + " , "+this.y);}

public static int count(){
return cnt;}

public static void main(String[] args){
Point p1 =new Point();
Point p2 = new Point(4);
Point p3 = new Point(2,4);
System.out.println("Number of Object: " + Point.count());
System.out.println("Number of Object: "+ count());}
}
