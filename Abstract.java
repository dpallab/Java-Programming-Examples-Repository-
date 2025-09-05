abstract class GeometricObject
{
    String color = "White";
    double weight = 1.0;

    String getColor()
    {
        return color;
    }

    double getWeight()
    {
        return weight;
    }

    abstract double findArea();
    abstract double findCircumference();
}

class Triangle extends GeometricObject
{
    double a;
    double b;
    double c;

    public Triangle(double a, double b, double c)
    {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public double findArea()
    {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public double findCircumference()
    {
        return a + b + c;
    }
}

class Main
{
    public static void main(String[] args)
    {
        Triangle tri = new Triangle(3, 3, 4);
        System.out.println("Colour is: " + tri.getColor());
        System.out.println("Weight is: " + tri.getWeight());
        System.out.println("Area is: " + tri.findArea());
        System.out.println("Circumference is: " + tri.findCircumference());
    }
}