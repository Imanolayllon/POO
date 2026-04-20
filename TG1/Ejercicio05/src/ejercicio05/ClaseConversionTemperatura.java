package ejercicio05;
public class ClaseConversionTemperatura {
    // ATRIBUTO
    private double temperaturaCentigrados;

    // CONSTRUCTOR
    public ClaseConversionTemperatura() {
    }
    public ClaseConversionTemperatura(double temperaturaCentigrados) {
        this.temperaturaCentigrados = temperaturaCentigrados;
    }

    // MÉTODOS
    public double getTemperaturaCentigrados() {
        return temperaturaCentigrados;
    }
    public void setTemperaturaCentigrados(double temperaturaCentigrados) {
        this.temperaturaCentigrados = temperaturaCentigrados;
    }
    public double convertirAFahrenheit() {
        return (temperaturaCentigrados * 9 / 5) + 32;
    }
}
