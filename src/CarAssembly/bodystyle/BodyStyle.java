package CarAssembly.bodystyle;

import java.math.BigDecimal;

public interface BodyStyle {
    String getName();
    String describe();
    BigDecimal getCost();
    BodyStyleType getBodyType();
    int getSeats();
    int getDoors();
}
