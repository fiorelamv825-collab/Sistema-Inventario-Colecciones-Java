import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);

    private static String leer(String mensaje) {
        System.out.print(mensaje);
        return sc.nextLine().trim();
    }
    private static int leerEntero(String mensaje) {
        while (true) {
            try { return Integer.parseInt(leer(mensaje)); }
            catch (NumberFormatException e) { System.out.println("Ingrese un número válido."); }
        }
    }

    public static void main(String[] args) {
        SistemaPrestamos sistema = new SistemaPrestamos();
        int opcion;
        do {
            System.out.println("\n==========================================");
            System.out.println(" SISTEMA DE PRÉSTAMOS DE EQUIPOS - UNAJ");
            System.out.println("==========================================");
            System.out.println("1. Mostrar inventario");
            System.out.println("2. Registrar equipo");
            System.out.println("3. Registrar solicitud normal");
            System.out.println("4. Registrar solicitud urgente / prioritaria");
            System.out.println("5. Atender siguiente solicitud normal");
            System.out.println("6. Atender siguiente solicitud prioritaria");
            System.out.println("7. Registrar devolución");
            System.out.println("8. Buscar equipo por nombre");
            System.out.println("9. Ver historial de movimientos");
            System.out.println("10. Ver categorías y códigos ordenados");
            System.out.println("11. Ver resumen de colecciones");
            System.out.println("0. Salir");
            opcion = leerEntero("Seleccione una opción: ");

            switch (opcion) {
                case 1 -> sistema.mostrarInventario();
                case 2 -> {
                    String codigo = leer("Código: ");
                    String nombre = leer("Nombre del equipo: ");
                    String categoria = leer("Categoría: ");
                    System.out.println(sistema.registrarEquipo(codigo, nombre, categoria)
                            ? "Equipo registrado." : "No se registró: el código ya existe.");
                }
                case 3, 4 -> {
                    String estudiante = leer("Nombre del estudiante: ");
                    String codigo = leer("Código del equipo solicitado: ");
                    int prioridad = leerEntero("Prioridad (1 urgente, 2 normal, 3 baja): ");
                    System.out.println(sistema.solicitarPrestamo(estudiante, codigo, prioridad, opcion == 4));
                }
                case 5 -> System.out.println(sistema.atenderSiguiente(false));
                case 6 -> System.out.println(sistema.atenderSiguiente(true));
                case 7 -> {
                    String codigo = leer("Código del equipo devuelto: ");
                    String estudiante = leer("Nombre del estudiante: ");
                    System.out.println(sistema.devolverEquipo(codigo, estudiante));
                }
                case 8 -> {
                    String texto = leer("Nombre o parte del nombre: ");
                    sistema.buscarPorNombre(texto).forEach(System.out::println);
                }
                case 9 -> sistema.mostrarHistorial();
                case 10 -> {
                    System.out.println("Categorías (orden de registro): " + sistema.getCategorias());
                    System.out.println("Códigos (ordenados): " + sistema.getCodigosOrdenados());
                }
                case 11 -> sistema.mostrarResumenColecciones();
                case 0 -> System.out.println("Gracias por utilizar el sistema.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}
