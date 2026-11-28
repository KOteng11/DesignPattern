package CarAssembly;

import CarAssembly.bodystyle.SedanBodyStyle;
import CarAssembly.chassis.*;
import CarAssembly.engine.*;
import CarAssembly.transmission.*;
import CarAssembly.wheel.*;
import CarAssembly.bodystyle.*;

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

        BodyStyle bodystyle = SedanBodyStyle.builder()
                    .setCost(new BigDecimal("6000"))
                    .setDoors(4)
                    .setSeats(5)
                    .build();

        System.out.println(engine.describe());
        System.out.println(chassis.describe());
        System.out.println(transmission.describe());
        System.out.println(wheel.describe());
        System.out.println(bodystyle.describe());
    }
}
