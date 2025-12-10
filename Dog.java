interface Animal{
  public void eat();}

interface Pet extends Animal{
public  void play();}

public class Dog implements Pet{
String breed;


Dog(String b){
this.breed=b;}

   public void eat(){
     System.out.println("The Dog is eating.");
}

public void play(){
System.out.println("The dog is playing.");}



public static void main(String[] args){

Dog d = new Dog("Jhonny");
d.eat();
d.play();

}
}

