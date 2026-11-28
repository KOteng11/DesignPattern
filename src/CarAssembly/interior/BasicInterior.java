package CarAssembly.interior;

import java.math.BigDecimal;

public class BasicInterior implements CarInterior{
    private BigDecimal cost;
    private double screenSizeInches;
    private SeatMaterial seatMaterial;

    public BasicInterior(CarInteriorBuilder builder){
        if (builder.cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        if (builder.screenSizeInches <= 0){
            throw new IllegalArgumentException("Screen size must be positive");
        }
        this.cost = builder.cost;
        this.screenSizeInches = builder.screenSizeInches;
        this.seatMaterial = builder.seatMaterial;
    }

    public static CarInteriorBuilder builder(){
        return new CarInteriorBuilder();
    }


    @Override
    public String getName() {
        return "Interior Type: Basic, " + "Screen Size(inches): " + screenSizeInches +
                " Seat Material: " + seatMaterial;
    }

    @Override
    public String describe() {
        return getName() + ", cost: $" + cost;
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
        return TrimLevel.BASIC;
    }

    public static class CarInteriorBuilder {
        private BigDecimal cost;
        private double screenSizeInches;
        private SeatMaterial seatMaterial;

        private CarInteriorBuilder(){}

        public CarInteriorBuilder setCost(BigDecimal cost) {
            this.cost = cost;
            return this;
        }

        public CarInteriorBuilder setScreenSizeInches(double screenSizeInches) {
            this.screenSizeInches = screenSizeInches;
            return this;
        }

        public CarInteriorBuilder setSeatMaterial(SeatMaterial seatMaterial) {
            this.seatMaterial = seatMaterial;
            return this;
        }

        public BasicInterior build(){
            return new BasicInterior(this);
        }
    }
}
