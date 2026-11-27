package CarAssembly.engine;

import java.math.BigDecimal;

public interface Engine {
    String getName();
    String describe();
    BigDecimal getCost();
    boolean isElectric();
    int getHorsePower();
    EngineType getEngineType();
}
