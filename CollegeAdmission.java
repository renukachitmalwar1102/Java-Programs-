import java.util.Scanner;

class UnderAgeException extends Exception{
 public UnderAgeException(String msg){
 super(msg); } 
}//end of class underageexception

class LowScoreException extends Exception{
public LowScoreException(String msg1){
super(msg1);} 
}//end of class lowscoreexception
class Student{
 private String name;
 private int age;
 private double score;

 Student(String n, int a, double s){
 this.name = n;
 this.age = a;
 this.score=s;}
 
public void applyForAdmission() throws UnderAgeException, LowScoreException {
       System.out.println("Checking admission eligibility for: " + this.name);

  
     if(this.age<18){
         throw new UnderAgeException("You are below eligible age, the minimum age is 18"); }
     else if (this.score<50){
          throw new LowScoreException("Sorry your score is below cutoff.");}
     else {
         System.out.println("Your are eligible and you can successfully apply for admission.");}
     }

}//end of class

public class CollegeAdmission{
 public static void main(String[] args){
Scanner sc= new Scanner(System.in);
System.out.println("Enter the number of students: ");
int num=sc.nextInt();
sc.nextLine();

Student[] S= new Student[num];

for(int i=0;i<S.length;i++){
System.out.println("Enter the name of the student: ");
String name= sc.nextLine();

System.out.println("Enter the age of the student: ");
int age= sc.nextInt();


System.out.println("Enter the score of the student: ");
double score= sc.nextDouble();
sc.nextLine();

S[i] = new Student(name,age,score);} //taking values

//checking using try-catch-catch

for(int i =0; i<S.length;i++){
try{
  S[i].applyForAdmission();
 }
catch(UnderAgeException e){

 System.out.println("Exception occurred ! "+ e.getMessage());
 }
catch(LowScoreException e){
 System.out.println("Low Score Exception ! "+ e.getMessage());
}
}//end of for loop

}//end of main

}//end of class






 


 