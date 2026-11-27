package CarAssembly.chassis;

import java.math.BigDecimal;

public interface Chassis {
    String getName();
    String describe();
    BigDecimal getCost();
    ChassisType getChassisType();
    double getWeightkg();
    double getMaxLoadkg();
    boolean isBodyOnFrame();
}
