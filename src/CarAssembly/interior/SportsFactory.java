package CarAssembly.interior;

import java.math.BigDecimal;

public class SportsFactory implements InteriorFactory{
    private final double SCREEN_SIZE = 25;
    private final BigDecimal COST = new BigDecimal("3000");

    public CarInterior createInterior(SeatMaterial material){
        return BasicInterior.builder()
                .setTrimLevel(TrimLevel.BASIC)
                .setCost(COST)
                .setScreenSizeInches(SCREEN_SIZE)
                .setSeatMaterial(material)
                .build();
    }
}
