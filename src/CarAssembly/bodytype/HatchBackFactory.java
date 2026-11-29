package CarAssembly.bodytype;

import java.math.BigDecimal;

public class HatchBackFactory implements BodyStyleFactory{
    private static final BigDecimal COST = new BigDecimal("4500");
    private static final int DOORS = 4;
    private static final int SEATS = 5;

    public BodyType createBodyStyle(){
        return HatchBackBodyType.builder()
                .setCost(COST)
                .setDoors(DOORS)
                .setSeats(SEATS)
                .setBodyType(BodyStyleType.HATCHBACK)
                .build();
    }
}
