package SOLID.L;

public class Cylinder implements Shape3D {
    private double radius;
    private double height;

    public Cylinder(double radius, double height){
        this.radius = radius;
        this.height = height;
    }

    @Override
    public double calcVolume() {
        return Math.PI * Math.pow(radius, 2) * height;
    }

    @Override
    public double calcArea() {
        return (2 * Math.PI * radius) * (radius + height);
    }

    @Override
    public double calcPerimeter(){
        return 0;
    }
}
