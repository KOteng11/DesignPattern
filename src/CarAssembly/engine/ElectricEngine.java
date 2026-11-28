package CarAssembly.engine;

import java.math.BigDecimal;

public class ElectricEngine implements Engine{
    private BigDecimal cost;
    private int horsePower;

    public ElectricEngine(EngineBuilder builder){
        if (builder.cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        if (builder.horsePower <= 0){
            throw new IllegalArgumentException("horsePower cannot be null");
        }
        this.cost = builder.cost;
        this.horsePower = builder.horsePower;
    }

    public static EngineBuilder builder(){
        return new EngineBuilder();
    }


    @Override
    public String getName() {
        return "Engine Type: Electric, " + "Horsepower: " + horsePower + " hp";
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
        return EngineType.ELECTRIC;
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

        private EngineBuilder(){}

        public EngineBuilder setCost(BigDecimal cost) {
            this.cost = cost;
            return this;
        }

        public EngineBuilder setHorsePower(int horsePower) {
            this.horsePower = horsePower;
            return this;
        }

        public ElectricEngine build(){
            return new ElectricEngine(this);
        }
    }
}
