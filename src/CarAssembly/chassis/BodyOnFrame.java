package CarAssembly.chassis;

import java.math.BigDecimal;

public class BodyOnFrame implements Chassis{
    private double weightKg;
    private double maxLoadKg;
    private BigDecimal cost;

    public BodyOnFrame(ChassisBuilder builder){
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
    }

    public static ChassisBuilder builder(){
        return new ChassisBuilder();
    }


    @Override
    public String getName() {
        return "Chassis Type: Body-On-Frame, " + "Weight: " + weightKg + "kg," + " Max Load: " + maxLoadKg + "kg";
    }

    @Override
    public String describe() {
        return getName() + ", cost: $" + getCost();
    }

    @Override
    public BigDecimal getCost() {
        return cost;
    }

    @Override
    public ChassisType getChassisType() {
        return ChassisType.BODY_ON_FRAME;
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

        public BodyOnFrame build(){
            return new BodyOnFrame(this);
        }
    }
}
