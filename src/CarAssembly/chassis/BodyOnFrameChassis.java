package CarAssembly.chassis;

import java.math.BigDecimal;

public class BodyOnFrameChassis implements Chassis{
    private final double weightKg;
    private final double maxLoadKg;
    private final BigDecimal cost;
    private final ChassisType chassisType;

    public BodyOnFrameChassis(ChassisBuilder builder){
        if (builder.weightKg <= 0){
            throw new IllegalArgumentException("Weight must be positive");
        }
        if (builder.maxLoadKg <= 0){
            throw new IllegalArgumentException("Max Load must be positive");
        }

        if (builder.cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        this.weightKg = builder.weightKg;
        this.maxLoadKg = builder.maxLoadKg;
        this.cost = builder.cost;
        this.chassisType = builder.chassisType;
    }

    public static ChassisBuilder builder(){
        return new ChassisBuilder();
    }


    @Override
    public String getName() {
        return "Chassis Type: " + chassisType.getLabel() + ", Weight: " + weightKg + " kg," + " Max Load: " + maxLoadKg + " kg";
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
    public ChassisType getChassisType() {
        return chassisType;
    }

    @Override
    public double getWeightkg() {
        return weightKg;
    }

    @Override
    public double getMaxLoadkg() {
        return maxLoadKg;
    }

    @Override
    public boolean isBodyOnFrame() {
        return getChassisType() == ChassisType.BODY_ON_FRAME;
    }

    public static class ChassisBuilder{
        private double weightKg;
        private double maxLoadKg;
        private BigDecimal cost;
        private ChassisType chassisType;

        private ChassisBuilder(){}

        public ChassisBuilder setWeightKg(double weightKg) {
            if (weightKg <= 0){
                throw new IllegalArgumentException("Weight must be positive");
            }
            this.weightKg = weightKg;
            return this;
        }

        public ChassisBuilder setMaxLoadKg(double maxLoadKg) {
            if (maxLoadKg <= 0){
                throw new IllegalArgumentException("Max load must be positive");
            }
            this.maxLoadKg = maxLoadKg;
            return this;
        }

        public ChassisBuilder setCost(BigDecimal cost) {
            if (cost.signum() <= 0){
                throw new IllegalArgumentException("Cost must be positive");
            }
            this.cost = cost;
            return this;
        }

        public ChassisBuilder setChassisType(ChassisType chassisType){
            this.chassisType = chassisType;
            return this;
        }

        public BodyOnFrameChassis build(){
            return new BodyOnFrameChassis(this);
        }
    }
}
