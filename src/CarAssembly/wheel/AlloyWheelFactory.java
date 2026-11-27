package CarAssembly.wheel;

import java.math.BigDecimal;

public class AlloyWheelFactory implements WheelFactory{
    private static final BigDecimal COST = new BigDecimal("1500.00");
    private static final double SIZE_INCHES = 15.20;

    public Wheel createWheel(){
        return AlloyWheel.builder()
                .setCost(COST)
                .setSizeInches(SIZE_INCHES)
                .build();
    }
}
