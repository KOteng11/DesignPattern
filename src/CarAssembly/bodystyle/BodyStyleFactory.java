package CarAssembly.bodystyle;

import java.math.BigDecimal;

public class BodyStyleFactory {
    public BodyStyle createBodyStyle(BodyStyleType type){
        return switch(type){
            case SEDAN -> SedanBodyStyle.builder()
                    .setCost(new BigDecimal("6000"))
                    .setDoors(4)
                    .setSeats(5)
                    .build();
            case SUV -> SuvBodyStyle.builder()
                    .setCost(new BigDecimal("8000"))
                    .setDoors(4)
                    .setSeats(5)
                    .build();
            case TRUCK -> TruckBodyStyle.builder()
                    .setCost(new BigDecimal("8000"))
                    .setDoors(2)
                    .setSeats(2)
                    .build();
            case HATCHBACK -> HatchBackBodyStyle.builder()
                    .setCost(new BigDecimal("4000"))
                    .setSeats(5)
                    .setDoors(4)
                    .build();
        };
    }
}
