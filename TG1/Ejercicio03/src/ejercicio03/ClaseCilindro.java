package ejercicio03;
public class ClaseCilindro {
    // ATRIBUTOS
    private double radio;
    private double altura;

    // CONSTRUCTOR
    public ClaseCilindro() {
    }
    public ClaseCilindro(double radio, double altura) {
        this.radio = radio;
        this.altura = altura;
    }

    // MÉTODOS
    public double getRadio() {
        return radio;
    }
    public void setRadio(double radio) {
        this.radio = radio;
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura(double altura) {
        this.altura = altura;
    }
    public double calcularVolumen() {
        return Math.PI * radio * radio * altura;
    }
}
