import java.util.List;
import java.util.Scanner;

/**
 * Caso práctico #6 - Control Escolar.
 * Simulación de consulta de alumnos con prórrogas de pago usando un Árbol Binario de Búsqueda.
 */
public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final ArbolAlumnos arbol = new ArbolAlumnos();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ", 0, 6);
            System.out.println();
            switch (opcion) {
                case 1 -> agregarAlumno();
                case 2 -> mostrarTodos();
                case 3 -> mostrarConProrrogas();
                case 4 -> buscarAlumno();
                case 5 -> editarAlumno();
                case 6 -> cargarDatosDePrueba();
                case 0 -> System.out.println("Saliendo del sistema. ¡Hasta luego!");
            }
            System.out.println();
        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("==============================================");
        System.out.println("   CONTROL ESCOLAR - PERIODO DE INSCRIPCIONES");
        System.out.println("==============================================");
        System.out.println(" 1. Agregar estudiante");
        System.out.println(" 2. Ver lista completa de alumnos");
        System.out.println(" 3. Ver alumnos con prórrogas pendientes");
        System.out.println(" 4. Buscar alumno por matrícula");
        System.out.println(" 5. Editar información de un alumno");
        System.out.println(" 6. Cargar datos de prueba");
        System.out.println(" 0. Salir");
        System.out.println("----------------------------------------------");
    }

    private static void agregarAlumno() {
        System.out.println("--- AGREGAR ESTUDIANTE ---");
        String matricula = leerTexto("Matrícula: ").toUpperCase();
        if (arbol.buscar(matricula) != null) {
            System.out.println("Error: ya existe un alumno con la matrícula " + matricula + ".");
            return;
        }
        String nombre = leerTexto("Nombre completo: ");
        int cuatrimestre = leerEntero("Cuatrimestre (1-12): ", 1, 12);
        int prorrogas = leerEntero("Prórrogas pendientes de liquidar: ", 0, 99);

        arbol.insertar(new Alumno(matricula, nombre, cuatrimestre, prorrogas));
        System.out.println("Alumno registrado correctamente.");
    }

    private static void mostrarTodos() {
        System.out.println("--- LISTA COMPLETA DE ALUMNOS ---");
        List<Alumno> lista = arbol.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("No hay alumnos registrados.");
            return;
        }
        System.out.printf("%-12s | %-35s%n", "MATRÍCULA", "NOMBRE");
        System.out.println("-".repeat(50));
        for (Alumno a : lista) {
            System.out.printf("%-12s | %-35s%n", a.getMatricula(), a.getNombre());
        }
        System.out.println("Total de alumnos: " + lista.size());
    }

    private static void mostrarConProrrogas() {
        System.out.println("--- ALUMNOS CON PRÓRROGAS PENDIENTES ---");
        List<Alumno> lista = arbol.listarConProrrogas();
        if (lista.isEmpty()) {
            System.out.println("No hay alumnos con prórrogas pendientes.");
            return;
        }
        System.out.printf("%-12s | %-35s | %s%n", "MATRÍCULA", "NOMBRE", "PRÓRROGAS");
        System.out.println("-".repeat(62));
        for (Alumno a : lista) {
            System.out.printf("%-12s | %-35s | %d%n",
                    a.getMatricula(), a.getNombre(), a.getProrrogasPendientes());
        }
        System.out.println("Total con prórrogas: " + lista.size());
    }

    private static void buscarAlumno() {
        System.out.println("--- BUSCAR ALUMNO ---");
        String matricula = leerTexto("Matrícula a buscar: ").toUpperCase();
        Alumno a = arbol.buscar(matricula);
        if (a == null) {
            System.out.println("No se encontró ningún alumno con esa matrícula.");
        } else {
            System.out.println("Matrícula:    " + a.getMatricula());
            System.out.println("Nombre:       " + a.getNombre());
            System.out.println("Cuatrimestre: " + a.getCuatrimestre());
            System.out.println("Prórrogas:    " + a.getProrrogasPendientes());
        }
    }

    private static void editarAlumno() {
        System.out.println("--- EDITAR INFORMACIÓN DE UN ALUMNO ---");
        String matricula = leerTexto("Matrícula del alumno: ").toUpperCase();
        Alumno a = arbol.buscar(matricula);
        if (a == null) {
            System.out.println("No se encontró ningún alumno con esa matrícula.");
            return;
        }
        int opcion;
        do {
            System.out.println();
            System.out.println("Alumno: " + a.getMatricula() + " - " + a.getNombre());
            System.out.println(" 1. Nombre        (actual: " + a.getNombre() + ")");
            System.out.println(" 2. Cuatrimestre  (actual: " + a.getCuatrimestre() + ")");
            System.out.println(" 3. Prórrogas     (actual: " + a.getProrrogasPendientes() + ")");
            System.out.println(" 0. Terminar edición");
            opcion = leerEntero("¿Qué dato deseas modificar?: ", 0, 3);
            switch (opcion) {
                case 1 -> {
                    a.setNombre(leerTexto("Nuevo nombre: "));
                    System.out.println("Nombre actualizado.");
                }
                case 2 -> {
                    a.setCuatrimestre(leerEntero("Nuevo cuatrimestre (1-12): ", 1, 12));
                    System.out.println("Cuatrimestre actualizado.");
                }
                case 3 -> {
                    int anterior = a.getProrrogasPendientes();
                    a.setProrrogasPendientes(leerEntero("Nueva cantidad de prórrogas pendientes: ", 0, 99));
                    System.out.println("Prórrogas actualizadas: " + anterior + " -> " + a.getProrrogasPendientes());
                    if (!a.tieneProrrogas()) {
                        System.out.println("El alumno ya no aparece en la lista de prórrogas pendientes.");
                    }
                }
            }
        } while (opcion != 0);
    }

    private static void cargarDatosDePrueba() {
        Alumno[] datos = {
            new Alumno("A2024050", "Laura Gómez Pérez", 3, 0),
            new Alumno("A2024020", "Carlos Ruiz Hernández", 5, 2),
            new Alumno("A2024080", "María López Díaz", 1, 1),
            new Alumno("A2024010", "José Martínez Cruz", 7, 0),
            new Alumno("A2024035", "Ana Torres Vázquez", 4, 3),
            new Alumno("A2024065", "Luis Sánchez Morales", 2, 0),
            new Alumno("A2024095", "Fernanda Castillo Ramos", 6, 1)
        };
        int agregados = 0;
        for (Alumno a : datos) {
            if (arbol.insertar(a)) agregados++;
        }
        System.out.println("Datos de prueba cargados: " + agregados + " alumno(s) nuevo(s).");
    }

    // ---------- Utilidades de lectura con validación ----------

    private static String leerTexto(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
            if (texto.isEmpty()) System.out.println("El campo no puede estar vacío.");
        } while (texto.isEmpty());
        return texto;
    }

    private static int leerEntero(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String linea = sc.nextLine().trim();
            try {
                int valor = Integer.parseInt(linea);
                if (valor >= min && valor <= max) return valor;
                System.out.println("Ingresa un número entre " + min + " y " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida, escribe un número entero.");
            }
        }
    }
}
