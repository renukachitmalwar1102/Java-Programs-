interface Calculator{
   public int operate(int a ,int b );}

interface Loggable{}

public class Adder implements Calculator,Loggable{
int n1;
int n2;

Adder(int a , int b ){
this.n1=a;
this.n2=b;}

public int operate( int a , int b){
return a+b;}

public static void main(String[] args){
Adder a = new Adder(4,65);
 System.out.println(a.operate(4,65));

if(a instanceof Loggable){
System.out.println("It is accessible to log in");}
else {
 System.out.println("Not Authorized.");}
}
}
