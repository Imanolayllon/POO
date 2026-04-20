package ejercicio04;
public class ClaseTrianguloRectangulo {
    // ATRIBUTOS
    private double cateto1;
    private double cateto2;

    // CONSTRUCTOR
    public ClaseTrianguloRectangulo() {
    }
    public ClaseTrianguloRectangulo(double cateto1, double cateto2) {
        this.cateto1 = cateto1;
        this.cateto2 = cateto2;
    }

    // MÉTODOS
    public double getCateto1() {
        return cateto1;
    }
    public void setCateto1(double cateto1) {
        this.cateto1 = cateto1;
    }
    public double getCateto2() {
        return cateto2;
    }
    public void setCateto2(double cateto2) {
        this.cateto2 = cateto2;
    }
    public double calcularArea() {
        return (cateto1 * cateto2) / 2;
    }
    public double calcularHipotenusa() {
        return Math.sqrt(cateto1 * cateto1 + cateto2 * cateto2);
    }
    public double calcularPerimetro() {
        return cateto1 + cateto2 + calcularHipotenusa();
    }
}
