package CarAssembly;

import CarAssembly.chassis.*;
import CarAssembly.engine.*;
import CarAssembly.interior.*;
import CarAssembly.transmission.*;
import CarAssembly.wheel.*;
import CarAssembly.bodytype.*;
import CarAssembly.interior.*;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args){
        EngineFactory engineFactory = new ElectricEngineFactory();
        Engine engine = engineFactory.createEngine();

        ChassisFactory chassisFactory = new BodyOnFrameFactory();
        Chassis chassis = chassisFactory.createChassis();

        TransmissionFactory transmissionFactory = new ManualFactory();
        Transmission  transmission = transmissionFactory.createTransmission();

        WheelFactory wheelfactory = new AlloyWheelFactory();
        Wheel wheel = wheelfactory.createWheel(TireType.PERFORMANCE);

        BodyStyleFactory bodyStyleFactory = new SuvFactory();
        BodyType bodyStyle = bodyStyleFactory.createBodyStyle();

        InteriorFactory interiorFactory = new BasicFactory();
        CarInterior interior = interiorFactory.createInterior(SeatMaterial.ALCANTARA);

        System.out.println(engine.describe());
        System.out.println(chassis.describe());
        System.out.println(transmission.describe());
        System.out.println(wheel.describe());
        System.out.println(bodyStyle.describe());
        System.out.println(interior.describe());
    }
}
