package CarAssembly.wheel;

import java.math.BigDecimal;

public class AlloyWheel implements Wheel{
    private BigDecimal cost;
    private double sizeInches;
    private TireType tireType;

    public AlloyWheel(AbstractWheelBuilder builder){
        if (builder.cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        if (builder.sizeInches <= 0){
            throw new IllegalArgumentException("Size must be positive");
        }
        this.cost = builder.cost;
        this.sizeInches = builder.sizeInches;
        this.tireType = builder.tireType;
    }

    public static AbstractWheelBuilder builder(){
        return new AbstractWheelBuilder();
    }

    @Override
    public String getName() {
        return "Wheel Type: Alloy, " + "Size(inches): " + sizeInches + "in" + ", Tire Type: " + tireType;
    }

    @Override
    public String describe() {
        return getName() + ", Cost: $" + cost;
    }

    public void setCost(BigDecimal cost){
        if (cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        this.cost = cost;
    }

    @Override
    public BigDecimal getCost() {
        if (cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        return cost;
    }

    @Override
    public WheelType getWheelType() {
        return WheelType.ALLOY;
    }

    @Override
    public double getSizeInches() {
        return sizeInches;
    }

    @Override
    public TireType getTiretype() {
        return tireType;
    }

    public static class AbstractWheelBuilder{
        private BigDecimal cost;
        private double sizeInches;
        private TireType tireType;

        public AbstractWheelBuilder setCost(BigDecimal cost){
            this.cost = cost;
            return this;
        }

        public AbstractWheelBuilder setSizeInches(double sizeInches){
            this.sizeInches = sizeInches;
            return this;
        }

        public AbstractWheelBuilder setTireType(TireType tireType){
            this.tireType = tireType;
            return this;
        }

        public AlloyWheel build(){
            return new AlloyWheel(this);
        }
    }
}
