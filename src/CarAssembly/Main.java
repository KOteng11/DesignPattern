package CarAssembly;

import CarAssembly.chassis.*;
import CarAssembly.engine.*;
import CarAssembly.interior.BasicInterior;
import CarAssembly.interior.SeatMaterial;
import CarAssembly.transmission.*;
import CarAssembly.wheel.*;
import CarAssembly.bodytype.*;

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
        Wheel wheel = wheelfactory.createWheel(TireType.PERFORMANCE);

        BodyStyleFactory bodyStyleFactory = new SuvFactory();
        BodyType bodyStyle = bodyStyleFactory.createBodyStyle();

        BasicInterior interior = BasicInterior.builder()
                        .setCost(new BigDecimal("3000"))
                        .setScreenSizeInches(20)
                        .setSeatMaterial(SeatMaterial.ALCANTARA)
                        .build();

        System.out.println(engine.describe());
        System.out.println(chassis.describe());
        System.out.println(transmission.describe());
        System.out.println(wheel.describe());
        System.out.println(bodyStyle.describe());
        System.out.println(interior.describe());
    }
}
