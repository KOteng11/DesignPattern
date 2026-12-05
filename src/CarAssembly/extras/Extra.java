package CarAssembly.extras;

import java.math.BigDecimal;

public enum Extra {
    SUNROOF("Sunroof", new BigDecimal("800")),
    NAVIGATION("Navigation", new BigDecimal("1500")),
    BACKUP_CAMERA("Backup Camera", new BigDecimal("500"));

    private final String label;
    private final BigDecimal cost;

    private Extra(String label, BigDecimal cost){
        this.label = label;
        this.cost = cost;
    }

    public String getLabel(){
        return label;
    }

    public BigDecimal getCost(){
        return cost;
    }
}
