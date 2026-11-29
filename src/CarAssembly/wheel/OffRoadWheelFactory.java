package CarAssembly.wheel;

import java.math.BigDecimal;

public class OffRoadWheelFactory implements WheelFactory{
    private static final BigDecimal COST = new BigDecimal("1300");
    private static final double SIZE_INCHES = 16.30;

    public Wheel createWheel(TireType type){
        return OffRoadWheel.builder()
                .setCost(COST)
                .setSizeInches(SIZE_INCHES)
                .setTireType(type)
                .setWheelType(WheelType.OFF_ROAD)
                .build();
    }
}
