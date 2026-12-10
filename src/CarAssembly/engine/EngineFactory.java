package CarAssembly.engine;

import java.math.BigDecimal;

public sealed interface EngineFactory permits DieselEngineFactory, ElectricEngineFactory, HybridEngineFactory,
                                                PetrolEngineFactory{
    public Engine createEngine();
}
