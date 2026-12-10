package CarAssembly.engine;

import java.math.BigDecimal;

public record ElectricEngine(int horsePower, BigDecimal cost) implements Engine {
    public ElectricEngine{
        Engine.validateSpecs(horsePower, cost);
    }

    @Override
    public String getName() {
        return getEngineType().getLabel();
    }

    @Override
    public String describe() {
        return "Engine Name: " + getName() + ", Horsepower: " + horsePower + " hp"  + ", Cost: $" + cost + ", isElectric: " +
                isElectric();
    }

    @Override
    public EngineType getEngineType() {
        return EngineType.ELECTRIC_ENGINE;
    }

    @Override
    public boolean isElectric() {
        return getEngineType() == EngineType.ELECTRIC_ENGINE;
    }
}
