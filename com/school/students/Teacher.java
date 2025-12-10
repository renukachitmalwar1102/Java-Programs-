/*package com.school.students;

public class Student{
public Student(){}

public void info(){
System.out.println("Student is inside com.school.students package");
}
public static void main(String [] args){}
}*/
/*package com.school.students;

public class Student {
    String name;
    int age;
    double marks;

    public Student(String name, int age, double marks) {
        this.name = name;
        this.age = age;
        this.marks = marks;
    }

    public void info() {
        System.out.println(name + " " + age + " " + marks);
    }
}*/
package com.school.students;

public class Teacher {
    String name;
    int age;


    public Teacher(String name, int age) {
        this.name = name;
        this.age = age;
        
    }

    public void info() {
        System.out.println(name + " " + age +".");
    }

   public static void main(String [] args){
     Teacher t = new Teacher("Smita", 23);
       t.info();
}
}
