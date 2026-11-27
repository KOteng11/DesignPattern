package CarAssembly.transmission;

import java.math.BigDecimal;

public class CvtFactory implements TransmissionFactory{
    private static final BigDecimal COST = new BigDecimal("2500");
    private static final int GEARS = 0;

    public Transmission createTransmission(){
        return CvtTransmission.builder()
                .setCost(COST)
                .setGear(GEARS)
                .build();
    }
}
