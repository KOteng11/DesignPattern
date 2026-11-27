package CarAssembly.transmission;

import java.math.BigDecimal;

public class AutomaticTransmission implements Transmission{
    private int gear;
    private BigDecimal cost;

    private AutomaticTransmission(TransmissionBuilder builder){
        if (builder.gear <= 0){
            throw new IllegalArgumentException("Gear must be positive");
        }
        if (builder.cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        this.gear = builder.gear;
        this.cost = builder.cost;
    }

    public static TransmissionBuilder builder(){
        return new TransmissionBuilder();
    }


    @Override
    public String getName() {
        return "Transmission Type: Automatic, " + "Gear: " + getGears();
    }

    @Override
    public String describe() {
        return getName() + ", cost: $" + getCost();
    }

    @Override
    public BigDecimal getCost() {
        if (cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        return cost;
    }

    @Override
    public TransmissionType getTransmissionType() {
        return TransmissionType.MANUAL;
    }

    @Override
    public int getGears() {
        return gear;
    }

    @Override
    public boolean isAutomatic() {
        return getTransmissionType() == TransmissionType.AUTOMATIC;
    }

    public static class TransmissionBuilder{
        private int gear;
        private BigDecimal cost;

        private TransmissionBuilder(){}

        public TransmissionBuilder setGear(int gear) {
            this.gear = gear;
            return this;
        }

        public TransmissionBuilder setCost(BigDecimal cost) {
            this.cost = cost;
            return this;
        }

        public AutomaticTransmission build(){
            return new AutomaticTransmission(this);
        }
    }
}
