import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Movimiento {
    private final String tipo;
    private final String codigoEquipo;
    private final String estudiante;
    private final LocalDateTime fecha;

    public Movimiento(String tipo, String codigoEquipo, String estudiante) {
        this.tipo = tipo;
        this.codigoEquipo = codigoEquipo;
        this.estudiante = estudiante;
        this.fecha = LocalDateTime.now();
    }
    @Override
    public String toString() {
        return fecha.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
                + " | " + tipo + " | " + codigoEquipo + " | " + estudiante;
    }
}
