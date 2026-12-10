package CarAssembly.engine;

import java.math.BigDecimal;

public sealed interface Engine permits ElectricEngine, DieselEngine, HybridEngine, PetrolEngine{
    public static void validateSpecs(int horsePower, BigDecimal cost){
        if (horsePower <= 0 || horsePower > 2000){
            throw new IllegalArgumentException("Horsepower must be positive.");
        }
        if (cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
    }

    String getName();
    String describe();
    EngineType getEngineType();
    boolean isElectric();
}
