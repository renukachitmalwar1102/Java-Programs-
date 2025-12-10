import java.util.Scanner;
 public class Num{
   public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);

    System.out.println("Enter first integer: ");
    int a = sc.nextInt();

    System.out.println("Enter second integer: ");
    int b = sc.nextInt();

    if(a>b)
        System.out.println("Minimum " + b);
    else
        System.out.println("Minimum " + a);
    }
}