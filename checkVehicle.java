import java.util.Scanner;
class Vehicle{
private String company;
private double price;

public Vehicle(){
this.company= "  ";
this.price= 0.0;
}

public Vehicle( String c ,double p){
this.company = c;
this.price=p;  }

public void Display(){
System.out.println("The company of the vehicle is : " + this.company + " and the price is: " + this.price);
} 
}//end of superclass vehicle class 

class Lightvehicle extends Vehicle{
private double milage;

public Lightvehicle(){
super();
this.milage= 0.0;
}

public Lightvehicle( String c , double p, double m){
super(c,p);
this.milage = m;}

public void Display(){
super.Display();
System.out.println(" The milage of the vehicle is: " + this.milage);
}

}//end of lightweight subclass

class Heavyvehicle extends Vehicle{
private double capacity;

public Heavyvehicle(){
super();
this.capacity= 0.0;
}

public Heavyvehicle( String c , double p, double c1 ){
super(c,p);
this.capacity= c1;}

public void Display(){
super.Display();
System.out.println(" The capacity of the vehicle is : " + this.capacity);}

}//End heavyvehicle subclass 



public class checkVehicle{
public static void main( String [] args){
Scanner sc = new Scanner(System.in);
System.out.println("Enter the number of vehicles : ");
int n = sc.nextInt();
sc.nextLine();

Vehicle[] V= new Vehicle[n];

// Accepting values 

for(int i=0; i<V.length;i++){
  System.out.println("Enter the name of the company of the vehicle : ");
  String name = sc.nextLine();
  sc.nextLine();

   System.out.println("Enter the  price of the vehicle : ");
   double price = sc.nextDouble();
   sc.nextLine();

  System.out.println("Enter the type  of the vehicle : ");
  String type = sc.nextLine();
  
  if( type.equalsIgnoreCase("Light")){
     System.out.println("Enter the milage of the vehicle : " );
     double mile= sc.nextDouble();
     sc.nextLine();
  
     V[i] = new Lightvehicle(name,price, mile);
}
   if(type.equalsIgnoreCase("Heavy")){
     System.out.println("Enter the capacity of the vehicle : ");
      double cap = sc.nextDouble();
      sc.nextLine();

      V[i] = new Heavyvehicle(name, price, cap);
}

}//End of accepting for loop

       for(int i=0;i<V.length;i++){
    V[i].Display();}
}//end of main

} //end of class




