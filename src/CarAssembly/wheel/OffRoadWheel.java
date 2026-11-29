package CarAssembly.wheel;

import java.math.BigDecimal;

public class OffRoadWheel implements Wheel{
    private final BigDecimal cost;
    private final double sizeInches;
    private final TireType tireType;
    private final WheelType wheelType;

    public OffRoadWheel(WheelBuilder builder){
        if (builder.cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        if (builder.sizeInches <= 0){
            throw new IllegalArgumentException("Size must be positive");
        }
        this.cost = builder.cost;
        this.sizeInches = builder.sizeInches;
        this.tireType = builder.tireType;
        this.wheelType = builder.wheelType;
    }

    public static WheelBuilder builder(){
        return new WheelBuilder();
    }

    @Override
    public String getName() {
        return "Wheel Type: " + wheelType.getLabel() + ", Size: " + sizeInches + " in" + ", Tire Type: " +
                tireType.getLabel();
    }

    @Override
    public String describe() {
        return getName() + ", Cost: $" + cost;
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
        return wheelType;
    }

    @Override
    public double getSizeInches() {
        return sizeInches;
    }

    @Override
    public TireType getTiretype() {
        return tireType;
    }

    public static class WheelBuilder {
        private BigDecimal cost;
        private double sizeInches;
        private TireType tireType;
        private WheelType wheelType;

        public WheelBuilder setCost(BigDecimal cost){
            this.cost = cost;
            return this;
        }

        public WheelBuilder setSizeInches(double sizeInches){
            this.sizeInches = sizeInches;
            return this;
        }

        public WheelBuilder setTireType(TireType tireType){
            this.tireType = tireType;
            return this;
        }

        public WheelBuilder setWheelType(WheelType wheelType){
            this.wheelType = wheelType;
            return this;
        }

        public OffRoadWheel build(){
            return new OffRoadWheel(this);
        }
    }
}
