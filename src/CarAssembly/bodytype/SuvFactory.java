package CarAssembly.bodytype;

import java.math.BigDecimal;

public class SuvFactory implements BodyTypeFactory {
    private static final BigDecimal COST = new BigDecimal("8000");
    private static final int DOORS = 4;
    private static final int SEATS = 5;

    public BodyType createBodyType(){
        return SuvBodyType.builder()
                .setCost(COST)
                .setDoors(DOORS)
                .setSeats(SEATS)
                .setBodyType(BodyStyleType.SUV)
                .build();
    }
}
