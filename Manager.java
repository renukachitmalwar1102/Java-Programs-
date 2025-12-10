public  class Manager extends Employee1 {
 private double bonus;

 public Manager(){
  super();
  this.bonus = 0.0;
}

public Manager( String s, int i , String d , double f, double b  ){
 super(i,s,d,f);
 this.bonus =b ;}

public double TotalSal(){
 return (Getsalary()+ this.bonus);}

public String toString(){
  return super.toString() + " The total salary is : " + TotalSal();}
}//End of class 