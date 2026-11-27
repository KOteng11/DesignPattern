package CarAssembly.wheel;

import java.math.BigDecimal;

public class OffRoadWheel implements Wheel{
    private BigDecimal cost;
    private double sizeInches;

    public OffRoadWheel(AbstractWheelBuilder builder){
        if (builder.cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        if (builder.sizeInches <= 0){
            throw new IllegalArgumentException("Size must be positive");
        }
        this.cost = builder.cost;
        this.sizeInches = builder.sizeInches;
    }

    public static AbstractWheelBuilder builder(){
        return new AbstractWheelBuilder();
    }

    @Override
    public String getName() {
        return "Wheel Type: Off-Road, " + "Size(inches): " + sizeInches;
    }

    @Override
    public String describe() {
        return getName() + ", cost: $" + cost;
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
        return null;
    }

    @Override
    public double getSizeInches() {
        return sizeInches;
    }

    @Override
    public TireType getTiretype() {
        return null;
    }

    public static class AbstractWheelBuilder{
        private BigDecimal cost;
        private double sizeInches;

        public AbstractWheelBuilder setCost(BigDecimal cost){
            this.cost = cost;
            return this;
        }

        public AbstractWheelBuilder setSizeInches(double sizeInches){
            this.sizeInches = sizeInches;
            return this;
        }

        public OffRoadWheel build(){
            return new OffRoadWheel(this);
        }
    }
}
