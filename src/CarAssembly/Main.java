package CarAssembly;

import CarAssembly.engine.*;
import CarAssembly.chassis.*;
import java.math.BigDecimal;

public class Main{
    public static void main(String[] args){
        EngineFactory engineFactory = new PetrolEngineFactory();
        Engine engine = engineFactory.createEngine();
        System.out.println(engine.describe());

        ChassisFactory chassisFactory = new BodyOnFrameChassisFactory();
        Chassis chassis = chassisFactory.createChassis();
        System.out.println(chassis.describe());
    }
}