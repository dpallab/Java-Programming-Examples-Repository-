// Interface for Area Calculation
interface Area {
    // Method to calculate area
    double calculateArea();
}

// Class implementing the Area interface for Rectangle
class Rectangle implements Area {
    private double length;
    private double width;

    // Constructor to initialize length and width
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    // Implementing the calculateArea method
    @Override
    public double calculateArea() {
        return length * width; // Area = length * width
    }
}

// Main class
public class AreaCalculationExample {
    public static void main(String[] args) {
        // Create a Rectangle object
        Rectangle rectangle = new Rectangle(5.0, 3.0);

        // Calculate and display the area
        double area = rectangle.calculateArea();
        System.out.println("Area of the rectangle: " + area);
    }
}