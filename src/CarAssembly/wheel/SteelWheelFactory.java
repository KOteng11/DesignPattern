package CarAssembly.wheel;

import java.math.BigDecimal;

public class SteelWheelFactory implements WheelFactory{
    private static final BigDecimal COST = new BigDecimal("1800");
    private static final double SIZE_INCHES = 16.30;

    public Wheel createWheel(TireType type){
        return SteelWheel.builder()
                .setCost(COST)
                .setSizeInches(SIZE_INCHES)
                .setTireType(type)
                .setWheelType(WheelType.STEEL)
                .build();
    }
}
