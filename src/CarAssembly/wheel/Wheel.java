package CarAssembly.wheel;

import java.math.BigDecimal;

public interface Wheel {
    String getName();
    String describe();
    BigDecimal getCost();
    WheelType getWheelType();
    double getSizeInches();
    TireType getTiretype();
}
