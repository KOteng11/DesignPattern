package CarAssembly.bodytype;

import java.math.BigDecimal;

public interface BodyType {
    String getName();
    String describe();
    BigDecimal getCost();
    BodyStyleType getBodyType();
    int getSeats();
    int getDoors();
}
