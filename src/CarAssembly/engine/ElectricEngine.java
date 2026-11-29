package CarAssembly.engine;

import java.math.BigDecimal;

public class ElectricEngine implements Engine{
    private final BigDecimal cost;
    private final int horsePower;
    private final EngineType engineType;

    public ElectricEngine(EngineBuilder builder){
        if (builder.cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        if (builder.horsePower <= 0){
            throw new IllegalArgumentException("horsePower cannot be null");
        }
        this.cost = builder.cost;
        this.horsePower = builder.horsePower;
        this.engineType = builder.engineType;
    }

    public static EngineBuilder builder(){
        return new EngineBuilder();
    }

    @Override
    public String getName() {
        return "Engine Type: " + engineType.getLabel() + ", Horsepower: " + horsePower + " hp";
    }

    @Override
    public String describe() {
        return getName() + ", Cost: $" + getCost();
    }

    @Override
    public BigDecimal getCost() {
        return cost;
    }

    @Override
    public EngineType getEngineType(){
        return EngineType.DIESEL;
    }

    @Override
    public boolean isElectric(){
        return getEngineType() == EngineType.ELECTRIC;
    }

    @Override
    public int getHorsePower(){
        return horsePower;
    }

    public static class EngineBuilder{
        private BigDecimal cost;
        private int horsePower;
        private EngineType engineType;


        private EngineBuilder(){}

        public EngineBuilder setCost(BigDecimal cost) {
            this.cost = cost;
            return this;
        }

        public EngineBuilder setHorsePower(int horsePower) {
            this.horsePower = horsePower;
            return this;
        }

        public EngineBuilder setEngineType(EngineType engineType){
            this.engineType = engineType;
            return this;
        }

        public ElectricEngine build(){
            return new ElectricEngine(this);
        }
    }
}
