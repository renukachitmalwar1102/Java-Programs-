import java.util.Scanner;

public class Employee {

    private String name;
    private int employ_id;
    private float salary;

    // Default constructor
    public Employee() {
        this.name = "NULL";
        this.employ_id = 0;
        this.salary = 0.0f;
    }

    // Parameterized Constructor
    public Employee(String n, int i, float s) {
        this.name = n;
        this.employ_id = i;
        this.salary = s;
    }

    public void set_name(String s2) {
        this.name = s2;
    }

    public void set_id(int i2) {
        this.employ_id = i2;
    }

    public void set_salary(float s1) {
        this.salary = s1;
    }

    public String get_name() {
        return this.name;
    }

    public int get_id() {
        return this.employ_id;
    }

    public float get_salary() {
        return this.salary;
    }

    public float performance_rating(float x) {
        if (x == 1.0f) {
            return this.salary;
        }
        else if (x > 1.0f) {
            this.salary = this.salary + (this.salary * x);
            return this.salary;
        }
        else {
            this.salary = this.salary - (this.salary * x);
            return this.salary;
        }
    } // end of function

    public String toString() {
        return "The name of the employee is " + this.name + " employe id is " + this.employ_id + " salary is " + this.salary;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the name of the employee: ");
        String name = sc.nextLine();
        System.out.println("Enter the ID");
        int id = sc.nextInt();
        System.out.println("Enter the salary of employee: ");
        float s = sc.nextFloat();

        Employee e = new Employee(name, id, s);
        e.performance_rating(2.5f);
        System.out.println(e.toString());
    } // end of main
} // end of class