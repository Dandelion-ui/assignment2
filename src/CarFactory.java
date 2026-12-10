import java.awt.*;
import java.util.Locale;

public class CarFactory {
    public static Car createCar(String CarType, int nrDoors, double enginePower, Color color, String modelName) {
        switch(CarType.toLowerCase()) {
            case "volvo":
                return new Volvo240(nrDoors, enginePower, color, modelName);
            case "saab":
                return new Saab95(nrDoors, enginePower, color, modelName);
            default: throw new IllegalArgumentException("Unknown cartype");
        }
    }
}
