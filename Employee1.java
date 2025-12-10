public class Employee1 {
    private String name;
    private int employID;
    private String dept;
    private double salary;

    // Default constructor
    public Employee1() {
        this.name = "NULL";
        this.dept = " ";
        this.employID = 0;
        this.salary = 0.0;
    }

    // Parameterized constructor
    public Employee1(int i, String n, String d, double d1) {
        this.employID = i;
        this.name = n;
        this.dept = d;
        this.salary = d1;
    }

public void SetID(int i){
this.employID=i;}

public void SetName(String n ){
this.name=n;}

public void SetDept(String d ){
this.dept=d;}

public void SetSal(double s ){
this.salary=s;}

public int GetID(){
return this.employID;}

public String Getname(){
return this.name;}

public String Getdept(){
return this.dept;}

public double Getsalary(){
return this.salary;}

public String toString(){
 return "The name of the employee is : " + Getname()+ " ID is : " + GetID() + " the department is " + Getdept() + " the salary is: " + Getsalary() ;}
}//END OF CLASS
 


