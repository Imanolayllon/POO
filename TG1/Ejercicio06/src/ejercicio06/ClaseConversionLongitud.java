package ejercicio06;
public class ClaseConversionLongitud {
    // ATRIBUTO
    private double metros;

    // CONSTRUCTOR
    public ClaseConversionLongitud() {
    }
    public ClaseConversionLongitud(double metros) {
        this.metros = metros;
    }

    // MÉTODOS
    public double getMetros() {
        return metros;
    }
    public void setMetros(double metros) {
        this.metros = metros;
    }
    public double convertirAPies() {
        return metros * 3.28084;
    }
    public double convertirAPulgadas() {
        return metros * 39.3701;
    }
}
