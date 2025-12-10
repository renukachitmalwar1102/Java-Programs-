import java.util.Scanner;
class MobileOS{
  public void display(){
System.out.println("We are talking about mobile OS");}
}//end of mobileos class

class Android extends MobileOS {
public void display(){
System.out.println("Android is mobile OS");}
}//end of android os class

class iOS extends MobileOS{
public void display(){
System.out.println("iOS is a mobile OS");}
} //end of ios class

public class checkOS{
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
MobileOS os = new MobileOS();
os.display();

System.out.println("after refrencing from parent class to the object of child class ");
os= new iOS(); //Parent class refrencing to child class 

os.display();


System.out.println("After refrencing to another child class android : ");
os= new Android();
os.display();
}//end of main
}//End of class

