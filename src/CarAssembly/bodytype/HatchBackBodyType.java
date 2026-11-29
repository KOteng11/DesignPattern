package CarAssembly.bodytype;

import java.math.BigDecimal;

public class HatchBackBodyType implements BodyType {
    private final BigDecimal cost;
    private final int seats;
    private final int doors;
    private final BodyStyleType bodyType;

    public HatchBackBodyType(BodyTypeBuilder builder){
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
        this.bodyType = builder.bodyType;
    }

    public static BodyTypeBuilder builder(){
        return new BodyTypeBuilder();
    }

    @Override
    public String getName() {
        return "Body Style: " + bodyType.getLabel() + ", Door: " + doors  + " Seat: " + seats;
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
    public BodyStyleType getBodyType() {
        return bodyType;
    }

    @Override
    public int getSeats() {
        return seats;
    }

    @Override
    public int getDoors() {
        return doors;
    }

    public static class BodyTypeBuilder {
        private BigDecimal cost;
        private int seats;
        private int doors;
        private BodyStyleType bodyType;

        private BodyTypeBuilder(){}

        public BodyTypeBuilder setCost(BigDecimal cost) {
            this.cost = cost;
            return this;
        }

        public BodyTypeBuilder setSeats(int seats) {
            this.seats = seats;
            return this;
        }

        public BodyTypeBuilder setDoors(int doors) {
            this.doors = doors;
            return this;
        }

        public BodyTypeBuilder setBodyType(BodyStyleType bodyType){
            this.bodyType = bodyType;
            return this;
        }

        public HatchBackBodyType build(){
            return new HatchBackBodyType(this);
        }
    }
}
