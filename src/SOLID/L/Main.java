package SOLID.L;


public class Main {
    public static void main(String[] args) {
        Shape2D rectangle = new Rectangle(10, 15);
        Shape2D circle = new Circle(30);
        Shape3D cuboid = new Cuboid(12, 19, 16);

        System.out.println(cuboid.calcPerimeter());
        System.out.println(cuboid.calcArea());
    }
}
