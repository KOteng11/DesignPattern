package CarAssembly.engine;

import java.math.BigDecimal;

public class ElectricEngineFactory implements EngineFactory {
    private static final int HORSEPOWER = 240;
    private static final BigDecimal COST = new BigDecimal("3600.00");

    @Override
    public Engine createEngine() {
        return ElectricEngine.builder()
                .setCost(COST)
                .setHorsePower(HORSEPOWER)
                .build();
    }
}
