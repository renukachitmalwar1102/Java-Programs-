import java.util.Scanner;
class Vehicle{
public static Scanner sc = new Scanner(System.in);
private String company;
private double price;
public Vehicle(){this.company=" "; this.price = 0;}
public Vehicle(String a, double b){this.company = a; this.price = b;}
public void accept(){
	System.out.print("Company name: ");
	this.company = sc.nextLine();
	System.out.print("Price: ");
	this.price = sc.nextDouble();
	sc.nextLine(); 
}
public String toString(){return ("Company Name: "+this.company +"\nPrice: "+this.price);}
public String getType(){return " not specified ";}
}//end of Vehhicle class

class LightMV extends Vehicle{
private final String type = "Light";
private double mileage;
public LightMV(){super(); this.mileage = 0;}
public LightMV(String a, double b, double c){super(a,b); this.mileage = c;}
public void accept(){
	super.accept();
	System.out.print("Mileage: ");
	this.mileage = sc.nextDouble();
}
public String toString(){return (super.toString() + "\nMileage: "+this.mileage);}
public String getType(){return this.type;}
}//end of LightMV

class HeavyMV extends Vehicle{
private final String type = "Heavy";
private int capacityInTons;
public HeavyMV(){super(); this.capacityInTons = 0; }
public HeavyMV(String a, double b, int c){super(a,b); this.capacityInTons = c;}
public void accept(){
	super.accept();
	System.out.print("Capacity In Tons: ");
	this.capacityInTons = sc.nextInt();
}
public String toString(){return (super.toString() + "\nCapacity In Tons: "+this.capacityInTons);}
public String getType(){return this.type;}
}//end of HeavyMV

public class TestVehicle{
public static void main(String[] args){
	Scanner sc = Vehicle.sc;
	System.out.print("Enter number of vehicles: ");
	int n = sc.nextInt();
	sc.nextLine();
	Vehicle v[] = new Vehicle[n];
	for (int i = 0 ; i<n; i++){
		v[i]=new Vehicle();
		System.out.println("\nSelect the type of vehicle(1 or 2): \n1)Light Motor Vehicle. \n2)Heavy Motor Vehicle.");
		int choice = sc.nextInt();
		sc.nextLine();
		if(choice==1){v[i] = new LightMV();}
		else{v[i] = new HeavyMV();}
		v[i].accept();
	}
	String l = "Light";
	String h = "Heavy";
	System.out.println("\nList of Light Motor Vehicles: ");
	for (int i = 0 ; i<n; i++){
		if(l.equals(v[i].getType())){System.out.println("\n"+v[i]);}
	}
	System.out.println("\nList of Heavy Motor Vehicles: ");
	for (int i = 0 ; i<n; i++){
		if(h.equals(v[i].getType())){System.out.println("\n"+v[i]);}
	}
	sc.close();
}//end of main
}//end of TestMV class