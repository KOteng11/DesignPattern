package CarAssembly.transmission;

import java.math.BigDecimal;

public class ManualFactory implements TransmissionFactory{
    private static final BigDecimal COST = new BigDecimal("1500");
    private static final int GEARS = 6;

    public Transmission createTransmission(){
        return ManualTransmission.builder()
                .setCost(COST)
                .setGear(GEARS)
                .build();
    }
}
