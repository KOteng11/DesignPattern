package CarAssembly.wheel;

public enum WheelType {
    ALLOY("Alloy"), STEEL("Steel"), OFF_ROAD("Off-road");

    private final String label;

    WheelType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
