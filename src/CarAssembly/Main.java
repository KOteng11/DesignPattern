package CarAssembly;

import CarAssembly.chassis.*;
import CarAssembly.engine.*;
import CarAssembly.transmission.*;
import CarAssembly.wheel.*;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args){
        EngineFactory engineFactory = new ElectricEngineFactory();
        Engine engine = engineFactory.createEngine();

        ChassisFactory chassisFactory = new BodyOnFrameFactory();
        Chassis chassis = chassisFactory.createChassis();

        TransmissionFactory transmissionFactory = new ManualFactory();
        Transmission  transmission = transmissionFactory.createTransmission();

        WheelFactory wheelfactory = new SteelWheelFactory();
        Wheel wheel = wheelfactory.createWheel();

        System.out.println(engine.describe());
        System.out.println(chassis.describe());
        System.out.println(transmission.describe());
        System.out.println(wheel.describe());
    }
}
