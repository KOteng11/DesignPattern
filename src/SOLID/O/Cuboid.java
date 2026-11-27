package SOLID.O;

public class Cuboid implements ICuboid{
    double length;
    double width;
    double height;

    @Override
    public double calculateArea() {
        return 2 * ((length * width) + (length * height) + (width * height));
    }

    @Override
    public double calcPerimeter() {
        return 4 * (length + width + height);
    }

    @Override
    public double calcVolume() {
        return length * width * height;
    }
}
