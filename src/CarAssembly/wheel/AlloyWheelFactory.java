package CarAssembly.wheel;

import java.math.BigDecimal;

public class AlloyWheelFactory implements WheelFactory{
    private static final BigDecimal COST = new BigDecimal("1500");
    private static final double SIZE_INCHES = 15.20;

    public Wheel createWheel(TireType type){
        return AlloyWheel.builder()
                .setCost(COST)
                .setSizeInches(SIZE_INCHES)
                .setTireType(type)
                .setWheelType(WheelType.ALLOY)
                .build();
    }
}
