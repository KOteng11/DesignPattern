package CarAssembly.engine;

public enum EngineType {
    PETROL("Petrol"), DIESEL("Diesel"), ELECTRIC("Electric"), HYBRID("Hybrid");

    private final String label;
    EngineType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
