package CarAssembly.wheel;

import java.math.BigDecimal;

public class OffRoadWheelFactory implements WheelFactory{
    private static final BigDecimal COST = new BigDecimal("1300.00");
    private static final double SIZE_INCHES = 16.30;

    public Wheel createWheel(){
        return SteelWheel.builder()
                .setCost(COST)
                .setSizeInches(SIZE_INCHES)
                .build();
    }
}
