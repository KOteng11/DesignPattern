package CarAssembly.car;

import CarAssembly.bodytype.*;
import CarAssembly.chassis.*;
import CarAssembly.engine.*;
import CarAssembly.interior.*;
import CarAssembly.transmission.*;
import CarAssembly.wheel.*;
import CarAssembly.extras.*;

import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

public class Car{
    private final Engine engine;
    private final Chassis chassis;
    private final BodyType bodyType;
    private final CarInterior carInterior;
    private final Transmission transmission;
    private final Wheel wheel;
    private final Set<Extra> extras;

    public Car(CarBuilder builder){
        this.engine = builder.engine;
        this.chassis = builder.chassis;
        this.bodyType = builder.bodyType;
        this.carInterior = builder.carInterior;
        this.transmission = builder.transmission;
        this.wheel = builder.wheel;
        this.extras = Set.copyOf(builder.extras);
    }

    public Engine getEngine() {
        return engine;
    }

    public Chassis getChassis() {
        return null;
    }

    public BodyType getBodyType() {
        return null;
    }

    public CarInterior getCarInterior() {
        return null;
    }

    public Transmission getTransmission() {
        return null;
    }

    public Wheel getWheel() {
        return null;
    }

    public Extra getExtra() {
        return null;
    }

    public String describe() {
        return "";
    }



    public static class CarBuilder{
        private final Engine engine;
        private final Chassis chassis;
        private final Transmission transmission;
        private BodyType bodyType;
        private CarInterior carInterior;
        private Wheel wheel;
        private final Set<Extra> extras = new LinkedHashSet<>();

        public CarBuilder(Engine engine, Chassis chassis, Transmission transmission){
            this.engine = Objects.requireNonNull(engine, "engine");
            this.chassis = Objects.requireNonNull(chassis, "chassis");
            this.transmission = Objects.requireNonNull(transmission, "transmission");
        }

        public CarBuilder setBodyType(BodyType bodyType) {
            this.bodyType = bodyType;
            return this;
        }

        public CarBuilder carInterior(CarInterior carInterior) {
            this.carInterior = carInterior;
            return this;
        }

        public CarBuilder wheel(Wheel wheel) {
            this.wheel = wheel;
            return this;
        }

        public CarBuilder addExtra(Extra extra) {
            this.extras.add(extra);
            return this;
        }

        public Car build(){
            return new Car(this);
        }
    }
}
