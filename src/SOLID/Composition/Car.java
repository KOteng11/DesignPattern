package SOLID.Composition;

public class Car {
    private IEngine engine;
    private IChasis chasis;
    private ISeats seats;
    private IWheels wheels;

    public Car(CarBuilder builder){
        this.engine = builder.engine;
        this.chasis = builder.chasis;
        this.seats = builder.seats;
        this.wheels = builder.wheels;
    }

    public void startCar(){
        engine.start();
        chasis.support();
        seats.sit();
        wheels.rotate();
        System.out.println("Car Started");
    }

    public static class CarBuilder{
        private IEngine engine;
        private IChasis chasis;
        private ISeats seats;
        private IWheels wheels;

        public CarBuilder setEngine(IEngine engine) {
            this.engine = engine;
            return this;
        }

        public CarBuilder setChasis(IChasis chasis) {
            this.chasis = chasis;
            return this;
        }

        public CarBuilder setSeats(ISeats seats) {
            this.seats = seats;
            return this;
        }

        public CarBuilder setWheels(IWheels wheels) {
            this.wheels = wheels;
            return this;
        }

        Car build(){
            return new Car(this);
        }
    }
}
