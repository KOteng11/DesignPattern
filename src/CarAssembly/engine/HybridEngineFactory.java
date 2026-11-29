package CarAssembly.engine;

import java.math.BigDecimal;

public class HybridEngineFactory implements EngineFactory{
    private static final int HORSEPOWER = 180;
    private static final BigDecimal COST = new BigDecimal("3000");
    @Override
    public Engine createEngine(){
        return HybridEngine.builder()
                .setCost(COST)
                .setHorsePower(HORSEPOWER)
                .setEngineType(EngineType.HYBRID)
                .build();
    }
}
