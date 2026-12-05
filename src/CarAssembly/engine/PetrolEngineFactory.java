package CarAssembly.engine;

import java.math.BigDecimal;

public class PetrolEngineFactory implements EngineFactory{
    private static final int HORSEPOWER = 200;
    private static final BigDecimal COST = new BigDecimal("3100");
    @Override
    public Engine createEngine(){
        return PetrolEngine.builder()
                .setCost(COST)
                .setHorsePower(HORSEPOWER)
                .setEngineType(EngineType.PETROL)
                .build();
    }
}
