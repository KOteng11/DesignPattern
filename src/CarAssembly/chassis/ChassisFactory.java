package CarAssembly.chassis;

import java.math.BigDecimal;

public sealed interface ChassisFactory permits UnibodyChassisFactory, SpaceFrameChassisFactory, BodyOnFrameChassisFactory{
    public Chassis createChassis();
}
