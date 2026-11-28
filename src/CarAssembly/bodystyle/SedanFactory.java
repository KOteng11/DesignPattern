package CarAssembly.bodystyle;

import java.math.BigDecimal;

public class SedanFactory implements BodyStyleFactory{
    private static final BigDecimal COST = new BigDecimal("6000");
    private static final int DOORS = 4;
    private static final int SEATS = 5;

    public BodyStyle createBodyStyle(){
        return SedanBodyStyle.builder()
                .setCost(COST)
                .setDoors(DOORS)
                .setSeats(SEATS)
                .build();
    }
}
