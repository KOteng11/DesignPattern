package CarAssembly.interior;

public enum SeatMaterial {
    CLOTH("Cloth"),
    VINYL("Vinyl"),
    SYNTHETIC_LEATHER("Synthetic Leather"),
    LEATHER("Leather"),
    ALCANTARA("Alcantara");

    private final String label;

    SeatMaterial(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
