package CarAssembly.chassis;

import java.math.BigDecimal;

public class BodyOnFrameFactory implements ChassisFactory{
    private static final BigDecimal COST = new BigDecimal("3595");
    private static final double WEIGHT_KG = 120.59;
    private static final double MAX_LOAD_KG = 240.78;

    public Chassis createChassis(){
        return BodyOnFrameChassis.builder()
                .setCost(COST)
                .setMaxLoadKg(MAX_LOAD_KG)
                .setWeightKg(WEIGHT_KG)
                .setChassisType(ChassisType.BODY_ON_FRAME)
                .build();
    }
}
