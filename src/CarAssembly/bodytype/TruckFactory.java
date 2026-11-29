package CarAssembly.bodytype;

import java.math.BigDecimal;

public class TruckFactory implements BodyStyleFactory{
    private static final BigDecimal COST = new BigDecimal("7350");
    private static final int DOORS = 2;
    private static final int SEATS = 2;

    public BodyType createBodyStyle(){
        return TruckBodyType.builder()
                .setCost(COST)
                .setDoors(DOORS)
                .setSeats(SEATS)
                .setBodyType(BodyStyleType.TRUCK)
                .build();
    }
}
