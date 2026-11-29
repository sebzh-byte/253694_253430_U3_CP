import java.util.ArrayList;
import java.util.List;

/**
 * Árbol Binario de Búsqueda (implementación artesanal) ordenado por matrícula.
 * - Subárbol izquierdo: matrículas menores.
 * - Subárbol derecho: matrículas mayores.
 * El recorrido inorden devuelve los alumnos ordenados por matrícula.
 */
public class ArbolAlumnos {
    private Nodo raiz;
    private int cantidad;

    public ArbolAlumnos() {
        raiz = null;
        cantidad = 0;
    }

    public boolean estaVacio() { return raiz == null; }
    public int getCantidad() { return cantidad; }

    /**
     * Inserta un alumno en la posición que le corresponde según su matrícula.
     * @return true si se insertó, false si la matrícula ya existía.
     */
    public boolean insertar(Alumno alumno) {
        Nodo nuevo = new Nodo(alumno);
        if (raiz == null) {
            raiz = nuevo;
            cantidad++;
            return true;
        }
        Nodo actual = raiz;
        while (true) {
            int cmp = alumno.getMatricula().compareTo(actual.dato.getMatricula());
            if (cmp == 0) {
                return false; // matrícula duplicada
            } else if (cmp < 0) {
                if (actual.izquierdo == null) { actual.izquierdo = nuevo; break; }
                actual = actual.izquierdo;
            } else {
                if (actual.derecho == null) { actual.derecho = nuevo; break; }
                actual = actual.derecho;
            }
        }
        cantidad++;
        return true;
    }

    /** Busca un alumno por matrícula. Devuelve null si no existe. */
    public Alumno buscar(String matricula) {
        Nodo actual = raiz;
        while (actual != null) {
            int cmp = matricula.compareTo(actual.dato.getMatricula());
            if (cmp == 0) return actual.dato;
            actual = (cmp < 0) ? actual.izquierdo : actual.derecho;
        }
        return null;
    }

    /** Lista completa de alumnos en orden de matrícula (recorrido inorden). */
    public List<Alumno> listarTodos() {
        List<Alumno> lista = new ArrayList<>();
        inorden(raiz, lista, false);
        return lista;
    }

    /** Lista de alumnos con prórrogas pendientes, en orden de matrícula. */
    public List<Alumno> listarConProrrogas() {
        List<Alumno> lista = new ArrayList<>();
        inorden(raiz, lista, true);
        return lista;
    }

    /** Recorrido inorden recursivo: izquierdo -> nodo -> derecho. */
    private void inorden(Nodo nodo, List<Alumno> lista, boolean soloConProrrogas) {
        if (nodo == null) return;
        inorden(nodo.izquierdo, lista, soloConProrrogas);
        if (!soloConProrrogas || nodo.dato.tieneProrrogas()) {
            lista.add(nodo.dato);
        }
        inorden(nodo.derecho, lista, soloConProrrogas);
    }

    /** Altura del árbol (0 si está vacío). */
    public int altura() { return altura(raiz); }

    private int altura(Nodo nodo) {
        if (nodo == null) return 0;
        return 1 + Math.max(altura(nodo.izquierdo), altura(nodo.derecho));
    }
}
