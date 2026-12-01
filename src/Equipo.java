public class Equipo {
    private final String codigo;
    private final String nombre;
    private final String categoria;
    private String estado; // DISPONIBLE, PRESTADO, MANTENIMIENTO

    public Equipo(String codigo, String nombre, String categoria) {
        this.codigo = codigo.trim().toUpperCase();
        this.nombre = nombre;
        this.categoria = categoria;
        this.estado = "DISPONIBLE";
    }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String toString() {
        return codigo + " | " + nombre + " | " + categoria + " | " + estado;
    }
}
