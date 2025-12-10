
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

public class checkOS1{
public static void main(String[] args){

iOS os = new iOS();
os.display();

System.out.println("after refrencing from child  class to the object of parent class ");
os= new MobileOS(); //child class refrencing to parent class 

os.display();


}//end of main
}//End of class