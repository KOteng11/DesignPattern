package CarAssembly.interior;

public enum TrimLevel {
    BASIC("Basic"), PREMIUM("Premium"), SPORTS("Sports");

    private final String label;

    TrimLevel(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
