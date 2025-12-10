import java.util.Scanner; 
public class Customer { private String name;
private int custom_id;
private float payment;
private int bill_no;

public Customer (){
this.name = "Null";
this.custom_id = 0;
this.payment= 0.0f;
this.bill_no= 00;}

public Customer ( String n, int c, float p, int b){
this.name = n;
this.custom_id = c;
this.payment= p;
this.bill_no=b;}

public  String toString(){
return ( "The name of the customer is : " + this.name + " the bill number is " + this.bill_no + " Customer id is " + this.custom_id + " has made a payment of " + this.payment 
);}

public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter the number of customers: ");
    int n1 = sc.nextInt();
    sc.nextLine(); // consume leftover newline after reading n1

    Customer[] C = new Customer[n1];

    for (int i = 0; i < n1; i++) {
        System.out.print("Enter the name of customer: ");
        String name1 = sc.nextLine();  // name input (safe after flushing)

        System.out.print("Enter Bill number: ");
        int bill = sc.nextInt();
        sc.nextLine(); // consume newline after int input

        System.out.print("Enter the Customer ID: ");
        int customer = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.print("Enter the payment made: ");
        float pay = sc.nextFloat();
        sc.nextLine(); // consume newline

        C[i] = new Customer(name1, customer, pay, bill);
    }

    System.out.println("\nCustomer Details:");
    for (int i = 0; i < n1; i++) {
        System.out.println(C[i].toString());
    }

    sc.close();
}
}
