package CarAssembly.bodytype;

public enum BodyStyleType {
    SEDAN("Sedan"), SUV("SUV"), HATCHBACK("Hatchback"), TRUCK("Truck");

    private final String label;

    BodyStyleType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
