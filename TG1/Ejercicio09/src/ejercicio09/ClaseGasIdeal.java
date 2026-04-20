package ejercicio09;
public class ClaseGasIdeal {
    // ATRIBUTOS
    private double temperatura;
    private double numeroDeMoles;
    private double volumen;
    
    private static final double R = 0.0821; 

    // CONSTRUCTOR
    public ClaseGasIdeal(double temperatura, double numeroDeMoles, double volumen) {
        this.temperatura = temperatura;
        this.numeroDeMoles = numeroDeMoles;
        this.volumen = volumen;
    }

    // MÉTODOS
    public double calcularPresion() {
        return (numeroDeMoles * R * temperatura) / volumen;
    }
}


