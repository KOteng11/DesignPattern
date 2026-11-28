package CarAssembly.interior;

import java.math.BigDecimal;

public interface CarInterior {
    String getName();
    String describe();
    BigDecimal getCost();
    SeatMaterial getSeatMaterial();
    double getScreenSizeInches();
    TrimLevel getTrimLevel();


}
