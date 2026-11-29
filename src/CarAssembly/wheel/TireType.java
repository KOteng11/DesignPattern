package CarAssembly.wheel;

public enum TireType {
    All_SEASON("All Season"), SUMMER("Summer"), WINTER("Winter"), PERFORMANCE("Performance"),
    OFF_ROAD("Off-road"), RUN_FLAT("Run Flat");

    private final String label;

    TireType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
