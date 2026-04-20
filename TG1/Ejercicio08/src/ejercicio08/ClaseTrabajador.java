package ejercicio08;
public class ClaseTrabajador {
    // ATRIBUTOS
    private String nombre;
    private double precioHora;
    private double horasTrabajadas;

    // CONSTRUCTOR
    public ClaseTrabajador() {
    }
    public ClaseTrabajador(String nombre, double precioHora, double horasTrabajadas) {
        this.nombre = nombre;
        this.precioHora = precioHora;
        this.horasTrabajadas = horasTrabajadas;
    }

    // MÉTODOS
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public double getPrecioHora() {
        return precioHora;
    }
    public void setPrecioHora(double precioHora) {
        this.precioHora = precioHora;
    }
    public double getHorasTrabajadas() {
        return horasTrabajadas;
    }
    public void setHorasTrabajadas(double horasTrabajadas) {
        this.horasTrabajadas = horasTrabajadas;
    }
    public double calcularSalarioBruto() {
        return precioHora * horasTrabajadas;
    }
    public double calcularImpuesto() {
        return calcularSalarioBruto() * 0.10;
    }
    public double calcularSalarioNeto() {
        return calcularSalarioBruto() - calcularImpuesto();
    }
}
