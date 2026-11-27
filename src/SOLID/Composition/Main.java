package SOLID.Composition;

public class Main {
    public static void main(String[] args) {
        Car car = new Car.CarBuilder()
                .setChasis(new Chasis())
                .setEngine(new Engine())
                .setSeats(new Seats())
                .setWheels(new Wheels())
                .build();
        car.startCar();
    }
}
