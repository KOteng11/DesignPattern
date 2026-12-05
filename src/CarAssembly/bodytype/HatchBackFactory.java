package CarAssembly.bodytype;

import java.math.BigDecimal;

public class HatchBackFactory implements BodyTypeFactory {
    private static final BigDecimal COST = new BigDecimal("4500");
    private static final int DOORS = 4;
    private static final int SEATS = 5;

    public BodyType createBodyType(){
        return HatchBackBodyType.builder()
                .setCost(COST)
                .setDoors(DOORS)
                .setSeats(SEATS)
                .setBodyType(BodyStyleType.HATCHBACK)
                .build();
    }
}
