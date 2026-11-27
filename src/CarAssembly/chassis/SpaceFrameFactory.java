package CarAssembly.chassis;

import java.math.BigDecimal;

public class SpaceFrameFactory implements ChassisFactory{
    private static final BigDecimal COST = new BigDecimal("4398.00");
    private static final double WEIGHT_KG =1120.99;
    private static final double MAX_LOAD_KG = 280.18;
    public Chassis createChassis(){
        return SpaceFrame.builder()
                .setCost(COST)
                .setMaxLoadKg(MAX_LOAD_KG)
                .setWeightKg(WEIGHT_KG)
                .build();
    }
}
