package ejercicio01;
public class ClaseTriangulo {
    // ATRIBUTOS
    private double base;
    private double altura;

    // CONSTRUCTOR
    public ClaseTriangulo() {
    }
    public ClaseTriangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    // MÉTODOS
    public double getBase() {
        return base;
    }
    public void setBase(double base) {
        this.base = base;
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public double calcularArea() {
        return (base * altura) / 2;
    }
}
