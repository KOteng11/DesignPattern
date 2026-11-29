package CarAssembly.interior;

import java.math.BigDecimal;

public class PremiumFactory implements InteriorFactory{
    private final double SCREEN_SIZE = 30;
    private final BigDecimal COST = new BigDecimal("2590");

    public CarInterior createInterior(SeatMaterial material){
        return BasicInterior.builder()
                .setTrimLevel(TrimLevel.BASIC)
                .setCost(COST)
                .setScreenSizeInches(SCREEN_SIZE)
                .setSeatMaterial(material)
                .build();
    }
}
