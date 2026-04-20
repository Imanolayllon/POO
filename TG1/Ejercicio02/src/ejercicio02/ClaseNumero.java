package ejercicio02;
public class ClaseNumero {
    // ATRIBUTO
    private double numeroReal;

    // CONSTRUCTOR
    public ClaseNumero() {
    }
    public ClaseNumero(double numeroReal) {
        this.numeroReal = numeroReal;
    }

    // MÉTODOS
    public double getNumeroReal() {
        return numeroReal;
    }
    public void setNumeroReal(double numeroReal) {
        this.numeroReal = numeroReal;
    }
    public double calcularCuadrado() {
        return numeroReal * numeroReal;
    }
    public double calcularCubo() {
        return numeroReal * numeroReal * numeroReal;
    }
}
