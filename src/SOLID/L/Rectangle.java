package SOLID.L;

public class Rectangle implements Shape2D {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public double calcArea() {
        return length * width;
    }


    @Override
    public double calcPerimeter() {
        return 2 * (length + width);
    }
}
