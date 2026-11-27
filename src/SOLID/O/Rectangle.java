package SOLID.O;

public class Rectangle implements IRectangle{
    private double length;
    private double width;

    @Override
    public double calculateArea() {
        return length * width;
    }

    @Override
    public double calcPerimeter() {
        return 2 * (length + width);
    }
}
