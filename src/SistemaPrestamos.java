import java.util.*;
import java.util.stream.Collectors;

/**
 * Sistema académico de préstamo de equipos.
 * Proyecto demostrativo de Java Collections Framework.
 */
public class SistemaPrestamos {
    private final List<Equipo> inventario = new ArrayList<>();
    private final LinkedList<Movimiento> historial = new LinkedList<>();
    private final Set<String> codigosUnicos = new HashSet<>();
    private final LinkedHashSet<String> categorias = new LinkedHashSet<>();
    private final SortedSet<String> codigosOrdenados = new TreeSet<>();
    private final Deque<Solicitud> colaLlegada = new ArrayDeque<>();
    private final PriorityQueue<Solicitud> colaPrioridad =
            new PriorityQueue<>(Comparator.comparingInt(Solicitud::getPrioridad)
                    .thenComparingLong(Solicitud::getOrdenRegistro));
    private long secuencia = 1;

    public SistemaPrestamos() {
        registrarEquipo("EQ-001", "Laptop Lenovo", "Cómputo");
        registrarEquipo("EQ-002", "Proyector Epson", "Audiovisual");
        registrarEquipo("EQ-003", "Tablet Samsung", "Cómputo");
        registrarEquipo("EQ-004", "Multímetro digital", "Electrónica");
        registrarEquipo("EQ-005", "Parlante portátil", "Audio");
    }

    public boolean registrarEquipo(String codigo, String nombre, String categoria) {
        String clave = codigo.trim().toUpperCase();
        if (codigosUnicos.contains(clave)) return false; // HashSet: evita duplicados
        Equipo equipo = new Equipo(clave, nombre, categoria);
        inventario.add(equipo);              // ArrayList: inventario consultable
        codigosUnicos.add(clave);             // HashSet: unicidad
        categorias.add(categoria);            // LinkedHashSet: categorías sin repetir, orden de llegada
        codigosOrdenados.add(clave);           // TreeSet: códigos ordenados
        return true;
    }

    public List<Equipo> getInventario() { return Collections.unmodifiableList(inventario); }
    public Set<String> getCategorias() { return Collections.unmodifiableSet(categorias); }
    public SortedSet<String> getCodigosOrdenados() { return Collections.unmodifiableSortedSet(codigosOrdenados); }

    private Equipo buscarEquipo(String codigo) {
        for (Equipo e : inventario) {
            if (e.getCodigo().equalsIgnoreCase(codigo.trim())) return e;
        }
        return null;
    }

    public String solicitarPrestamo(String estudiante, String codigo, int prioridad, boolean urgente) {
        Equipo equipo = buscarEquipo(codigo);
        if (equipo == null) return "No existe un equipo con ese código.";
        if (!"DISPONIBLE".equals(equipo.getEstado())) return "El equipo no está disponible.";
        if (prioridad < 1 || prioridad > 3) return "Prioridad inválida (1 urgente, 2 normal, 3 baja).";

        Solicitud s = new Solicitud(estudiante, codigo, prioridad, secuencia++);
        if (urgente) colaPrioridad.offer(s); // PriorityQueue: prioridad y luego antigüedad
        else colaLlegada.offerLast(s);       // ArrayDeque: FIFO
        return "Solicitud registrada correctamente.";
    }

    public String atenderSiguiente(boolean atenderUrgentes) {
        Solicitud s = atenderUrgentes ? colaPrioridad.poll() : colaLlegada.pollFirst();
        if (s == null) return "No hay solicitudes en esa cola.";
        Equipo equipo = buscarEquipo(s.getCodigoEquipo());
        if (equipo == null || !"DISPONIBLE".equals(equipo.getEstado()))
            return "La solicitud de " + s.getEstudiante() + " no pudo atenderse: equipo no disponible.";
        equipo.setEstado("PRESTADO");
        historial.addFirst(new Movimiento("PRÉSTAMO", equipo.getCodigo(), s.getEstudiante()));
        return "Préstamo realizado: " + s.getEstudiante() + " recibió " + equipo.getNombre();
    }

    public String devolverEquipo(String codigo, String estudiante) {
        Equipo equipo = buscarEquipo(codigo);
        if (equipo == null) return "Equipo no encontrado.";
        if (!"PRESTADO".equals(equipo.getEstado())) return "El equipo no figura como prestado.";
        equipo.setEstado("DISPONIBLE");
        historial.addFirst(new Movimiento("DEVOLUCIÓN", equipo.getCodigo(), estudiante));
        return "Devolución registrada. Equipo disponible nuevamente.";
    }

    public boolean cambiarEstado(String codigo, String nuevoEstado) {
        Equipo equipo = buscarEquipo(codigo);
        if (equipo == null) return false;
        if (!Arrays.asList("DISPONIBLE", "PRESTADO", "MANTENIMIENTO").contains(nuevoEstado)) return false;
        equipo.setEstado(nuevoEstado);
        return true;
    }

    public List<Equipo> buscarPorNombre(String texto) {
        return inventario.stream()
                .filter(e -> e.getNombre().toLowerCase().contains(texto.toLowerCase()))
                .collect(Collectors.toList());
    }

    public void mostrarInventario() {
        System.out.println("\n--- INVENTARIO ---");
        if (inventario.isEmpty()) { System.out.println("No hay equipos."); return; }
        inventario.forEach(System.out::println); // recorrido de ArrayList
        System.out.println("Total: " + inventario.size());
    }

    public void mostrarHistorial() {
        System.out.println("\n--- HISTORIAL (más reciente primero) ---");
        if (historial.isEmpty()) System.out.println("Sin movimientos registrados.");
        else historial.forEach(System.out::println); // LinkedList
    }

    public void mostrarResumenColecciones() {
        System.out.println("\n--- RESUMEN DE COLECCIONES ---");
        System.out.println("ArrayList / inventario: " + inventario.size() + " equipos");
        System.out.println("HashSet / códigos únicos: " + codigosUnicos.size());
        System.out.println("LinkedHashSet / categorías: " + categorias);
        System.out.println("TreeSet / códigos ordenados: " + codigosOrdenados);
        System.out.println("ArrayDeque / solicitudes normales: " + colaLlegada.size());
        System.out.println("PriorityQueue / solicitudes urgentes: " + colaPrioridad.size());
        System.out.println("LinkedList / movimientos: " + historial.size());
    }

    public void procesarTodasUrgentes() {
        while (!colaPrioridad.isEmpty()) System.out.println(atenderSiguiente(true));
    }
}
