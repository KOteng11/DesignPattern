package CarAssembly.interior;

import java.math.BigDecimal;

public class PremiumInterior implements CarInterior{
    private final BigDecimal cost;
    private final double screenSizeInches;
    private final SeatMaterial seatMaterial;
    private final TrimLevel trimLevel;

    public PremiumInterior(InteriorBuilder builder){
        if (builder.cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        if (builder.screenSizeInches <= 0){
            throw new IllegalArgumentException("Screen size must be positive");
        }
        this.cost = builder.cost;
        this.screenSizeInches = builder.screenSizeInches;
        this.seatMaterial = builder.seatMaterial;
        this.trimLevel = builder.trimLevel;
    }

    public static InteriorBuilder builder(){
        return new InteriorBuilder();
    }


    @Override
    public String getName() {
        return "Interior Type: " + trimLevel.getLabel() + ", Screen Size: " + screenSizeInches + " in" +
                ", Seat Material: " + seatMaterial.getLabel();
    }

    @Override
    public String describe() {
        return getName() + ", Cost: $" + cost;
    }

    @Override
    public BigDecimal getCost() {
        return cost;
    }

    @Override
    public SeatMaterial getSeatMaterial() {
        return seatMaterial;
    }

    @Override
    public double getScreenSizeInches() {
        return screenSizeInches;
    }

    @Override
    public TrimLevel getTrimLevel() {
        return trimLevel;
    }

    public static class InteriorBuilder {
        private BigDecimal cost;
        private double screenSizeInches;
        private SeatMaterial seatMaterial;
        private TrimLevel trimLevel;

        private InteriorBuilder(){}

        public InteriorBuilder setCost(BigDecimal cost) {
            this.cost = cost;
            return this;
        }

        public InteriorBuilder setScreenSizeInches(double screenSizeInches) {
            this.screenSizeInches = screenSizeInches;
            return this;
        }

        public InteriorBuilder setSeatMaterial(SeatMaterial seatMaterial) {
            this.seatMaterial = seatMaterial;
            return this;
        }

        public InteriorBuilder setTrimLevel(TrimLevel trimLevel){
            this.trimLevel = trimLevel;
            return this;
        }

        public PremiumInterior build(){
            return new PremiumInterior(this);
        }
    }
}
