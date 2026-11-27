package CarAssembly.transmission;

import java.math.BigDecimal;

public class AutomaticFactory implements TransmissionFactory{
    private static final BigDecimal COST = new BigDecimal("2000");
    private static final int GEARS = 8;

    public Transmission createTransmission(){
        return AutomaticTransmission.builder()
                .setCost(COST)
                .setGear(GEARS)
                .build();
    }
}
