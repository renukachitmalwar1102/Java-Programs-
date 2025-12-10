<<<<<<< HEAD
import java.util.Scanner;
public class TWODArray{
  public static void main(String[] args){
     Scanner sc= new Scanner(System.in);
    System.out.println("Enter number of rows: ");
    int rows = sc.nextInt();
    System.out.println("Enter the num ber of columns: ");
    int cols = sc.nextInt();
    int [][] matrix = new int[rows][cols];
     System.out.println("Enter values : ");
       for(int i=0; i<rows;i++){
            for(int j =0; j<cols;j++){
              matrix[i][j] = sc.nextInt();}
       }
     System.out.println("Your Matrix: ");
       for(int i=0; i<rows; i++){
         for(int j=0;j<cols;j++){
          System.out.println(matrix[i][j] + " ");}
        System.out.println();}
        

}
}
=======
import java.util.Scanner;
public class TWODArray{
  public static void main(String[] args){
     Scanner sc= new Scanner(System.in);
    System.out.println("Enter number of rows: ");
    int rows = sc.nextInt();
    System.out.println("Enter the num ber of columns: ");
    int cols = sc.nextInt();
    int [][] matrix = new int[rows][cols];
     System.out.println("Enter values : ");
       for(int i=0; i<rows;i++){
            for(int j =0; j<cols;j++){
              matrix[i][j] = sc.nextInt();}
       }
     System.out.println("Your Matrix: ");
       for(int i=0; i<rows; i++){
         for(int j=0;j<cols;j++){
          System.out.println(matrix[i][j] + " ");}
        System.out.println();}
        

}
}
>>>>>>> 48387427009687f41af35bd67c8795df08732d0f
