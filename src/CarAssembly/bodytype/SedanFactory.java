package CarAssembly.bodytype;

import java.math.BigDecimal;

public class SedanFactory implements BodyStyleFactory{
    private static final BigDecimal COST = new BigDecimal("6000");
    private static final int DOORS = 4;
    private static final int SEATS = 5;

    public BodyType createBodyStyle(){
        return SedanBodyType.builder()
                .setCost(COST)
                .setDoors(DOORS)
                .setSeats(SEATS)
                .setBodyType(BodyStyleType.SEDAN)
                .build();
    }
}
