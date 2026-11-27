package SOLID.Inheritance;

public class Vehicle{
    private String brand;
    private String model;
    public int year;

    public Vehicle(String brand, String model, int year){
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public void start(){
        System.out.println("Vehicle is starting");
    }

    public void stop(){
        System.out.println("Vehicle is stopping");
    }
}
