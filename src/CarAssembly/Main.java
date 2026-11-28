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

        BodyStyleFactory factory = new BodyStyleFactory();
        BodyStyle bodyStyle = factory.createBodyStyle(BodyStyleType.SEDAN);

        System.out.println(engine.describe());
        System.out.println(chassis.describe());
        System.out.println(transmission.describe());
        System.out.println(wheel.describe());
        System.out.println(bodyStyle.describe());
    }
}
