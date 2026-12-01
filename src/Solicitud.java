public class Solicitud {
    private final String estudiante;
    private final String codigoEquipo;
    private final int prioridad; // 1 = urgente, 2 = normal, 3 = baja
    private final long ordenRegistro;

    public Solicitud(String estudiante, String codigoEquipo, int prioridad, long ordenRegistro) {
        this.estudiante = estudiante;
        this.codigoEquipo = codigoEquipo.trim().toUpperCase();
        this.prioridad = prioridad;
        this.ordenRegistro = ordenRegistro;
    }
    public String getEstudiante() { return estudiante; }
    public String getCodigoEquipo() { return codigoEquipo; }
    public int getPrioridad() { return prioridad; }
    public long getOrdenRegistro() { return ordenRegistro; }

    @Override
    public String toString() {
        return "Estudiante: " + estudiante + " | Equipo: " + codigoEquipo
                + " | Prioridad: " + prioridad + " | Registro: " + ordenRegistro;
    }
}
