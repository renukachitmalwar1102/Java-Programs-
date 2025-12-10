interface Shape {
    public final static double PI = 3.14;
    public double Area();
}

class Circle implements Shape {
    private double radius;

    public Circle(double b) {
        this.radius = b;
    }

    public double getradius() {
        return this.radius;
    }

    //@Override
   public double Area() {
        // Area of a circle = πr²
        return (PI * this.radius * this.radius);
    }
}

class Sphere extends Circle {

    public Sphere(double m) {
        super(m);
    }

    @Override
    public double Area() {
        // Surface area of a sphere = 4πr²
        return (4 * PI * getradius() * getradius());
    }
}

public class Main_extend {
    public static void main(String[] args) {
        Shape s;

        s = new Sphere(7.0);
        System.out.println("Area: " + s.Area());
    }
}
