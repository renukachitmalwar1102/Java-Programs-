import java.util.Scanner;
public class JaggedArr{
 public static void main(String[] args){
Scanner sc= new Scanner(System.in);
System.out.print("Enter the Number of rows: ");
int rows = sc.nextInt();
int[][] arr1 = new int[rows][];
for(int i= 0;i<rows;i++){
System.out.print("Enter number of columns  for " + i + " ");
int cols =sc.nextInt();
arr1[i]=new int[cols];

//input
System.out.println("Enter" + cols + "Values for row" + i + " : ");
for(int j =0 ;j<cols;j++){
arr1[i][j] = sc.nextInt();} 
}
//Display
System.out.print("Your Array is : ");
for(int i =0; i<arr1.length;i++){
for(int j=0; j<arr1[i].length;j++){
System.out.print(arr1[i][j] + " ");}
System.out.println();}
}
}