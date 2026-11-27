package SOLID.Inheritance;

public class Motocycle extends Vehicle{
    public Motocycle(String brand, String model, int year){
        super(brand, model, year);
    }

    @Override
    public void start(){
        System.out.println("Motocycle is starting");
    }

    @Override
    public void stop(){
        System.out.println("Motocycle is stopping");
    }
}
