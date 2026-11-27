package CarAssembly.chassis;

import java.math.BigDecimal;

public class UnibodyFactory implements ChassisFactory{
    private static final BigDecimal COST = new BigDecimal("5234.92");
    private static final double WEIGHT_KG = 140.67;
    private static final double MAX_LOAD_KG = 210.32;

    public Chassis createChassis(){
        return Unibody.builder()
                .setCost(COST)
                .setMaxLoadKg(MAX_LOAD_KG)
                .setWeightKg(WEIGHT_KG)
                .build();
    }
}
