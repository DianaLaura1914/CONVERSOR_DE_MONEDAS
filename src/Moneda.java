public class Moneda {
    private String nombre;
    private String codigo;
    private double tasaCambio;

    public Moneda(String nombre, String codigo, double tasaCambio) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.tasaCambio = tasaCambio;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getTasaCambio() {
        return tasaCambio;
    }
}
