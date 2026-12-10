package CarAssembly;

import CarAssembly.engine.*;
import java.math.BigDecimal;

public class Main{
    public static void main(String[] args){
        EngineFactory factory = new HybridEngineFactory();
        Engine engine = factory.createEngine();
        System.out.println(engine.describe());
    }
}