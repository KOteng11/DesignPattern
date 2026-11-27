package SOLID.Inheritance;

public class Car extends Vehicle {
    private int numberOfDoors;
    private int numberOfWheels;

    public Car(String brand, String model, int year){
        super(brand, model, year);
    }

    @Override
    public void start(){
        System.out.println("Car is starting");
    }

    @Override
    public void stop(){
        System.out.println("Car is stopping");
    }

}
