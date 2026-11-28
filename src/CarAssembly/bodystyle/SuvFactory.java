package CarAssembly.bodystyle;

import java.math.BigDecimal;

public class SuvFactory implements BodyStyleFactory{
    private static final BigDecimal COST = new BigDecimal("8000");
    private static final int DOORS = 4;
    private static final int SEATS = 5;

    public BodyStyle createBodyStyle(){
        return SuvBodyStyle.builder()
                .setCost(COST)
                .setDoors(DOORS)
                .setSeats(SEATS)
                .build();
    }
}
