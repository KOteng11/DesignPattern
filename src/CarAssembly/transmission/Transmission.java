package CarAssembly.transmission;

import java.math.BigDecimal;

public interface Transmission {
    String getName();
    String describe();
    BigDecimal getCost();
    TransmissionType getTransmissionType();
    int getGears();
    boolean isAutomatic();
}
