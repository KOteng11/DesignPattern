package CarAssembly.chassis;

public enum ChassisType {
    UNIBODY("Unibody"), BODY_ON_FRAME("Body-on-frame"), SPACEFRAME("Spaceframe");

    private final String label;

    ChassisType(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }
}
