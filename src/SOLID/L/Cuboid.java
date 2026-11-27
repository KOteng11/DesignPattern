package SOLID.L;

public class Cuboid implements Shape3D {
    double length;
    double width;
    double height;

    public Cuboid(double length, double width, double height) {
        this.length = length;
        this.width = width;
        this.height = height;
    }

    @Override
    public double calcArea() {
        return 2 * ((length * width) + (length * height) + (width * height));
    }

    public double calcPerimeter() {
        return 4 * (length + width + height);
    }

    @Override
    public double calcVolume() {
        return length * width * height;
    }
}
