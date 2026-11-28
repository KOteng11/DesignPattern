package CarAssembly.bodystyle;

import java.math.BigDecimal;

public class HatchBackBodyStyle implements BodyStyle{
    private BigDecimal cost;
    private int seats;
    private int doors;

    public HatchBackBodyStyle(SedanBodyStyleBuilder builder){
        if (builder.cost.signum() <= 0){
            throw new IllegalArgumentException("Cost must be positive");
        }
        if (builder.seats <= 0){
            throw new IllegalArgumentException("Seats must be positive");
        }
        if (builder.doors < 2){
            throw new IllegalArgumentException("Doors must be greater or equal to 2");
        }

        this.cost = builder.cost;
        this.seats = builder.seats;
        this.doors = builder.doors;
    }

    public static SedanBodyStyleBuilder builder(){
        return new SedanBodyStyleBuilder();
    }

    @Override
    public String getName() {
        return "Body Style: HatchBack, " + "Doors: " + doors  + " Seats: " + seats;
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
    public BodyStyleType getBodyType() {
        return BodyStyleType.SEDAN;
    }

    @Override
    public int getSeats() {
        return seats;
    }

    @Override
    public int getDoors() {
        return doors;
    }

    public static class SedanBodyStyleBuilder{
        private BigDecimal cost;
        private int seats;
        private int doors;

        private SedanBodyStyleBuilder(){}

        public SedanBodyStyleBuilder setCost(BigDecimal cost) {
            this.cost = cost;
            return this;
        }

        public SedanBodyStyleBuilder setSeats(int seats) {
            this.seats = seats;
            return this;
        }

        public SedanBodyStyleBuilder setDoors(int doors) {
            this.doors = doors;
            return this;
        }

        public HatchBackBodyStyle build(){
            return new HatchBackBodyStyle(this);
        }
    }
}
