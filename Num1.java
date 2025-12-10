import java.util.Scanner;
 public class Num1{
   public static int minimum(int a, int b){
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
    
    int c = minimum(a,b);
    System.out.println("Minimum number is : "+ c);}
}