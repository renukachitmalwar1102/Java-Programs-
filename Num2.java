import java.util.Scanner;
 public class Num2{
  int minimum(int a, int b){
     if(a<b)
          return a;
     else
         return b;}
  public static void main (String[] args){
     Scanner sc = new Scanner(System.in);
    
     System.out.println("Enter first integer: ");
     int a = sc.nextInt();
    
     System.out.println("Enter second integer: ");
     int b = sc.nextInt();
     
     Num2 mini= new Num2();
     int min = mini.minimum(a,b);
     System.out.println(" Minimum number is : " + min);
     
     sc.close();
    }
}