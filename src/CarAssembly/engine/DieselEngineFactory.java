package CarAssembly.engine;

import java.math.BigDecimal;

public class DieselEngineFactory implements EngineFactory{
    private static final int HORSEPOWER = 120;
    private static final BigDecimal COST = new BigDecimal("2500");
    @Override
    public Engine createEngine(){
        return DieselEngine.builder()
                .setCost(COST)
                .setHorsePower(HORSEPOWER)
                .setEngineType(EngineType.DIESEL)
                .build();
    }
}
