/**
 * Nodo del árbol binario: guarda un alumno y las referencias a sus hijos.
 */
public class Nodo {
    Alumno dato;
    Nodo izquierdo;
    Nodo derecho;

    public Nodo(Alumno dato) {
        this.dato = dato;
        this.izquierdo = null;
        this.derecho = null;
    }
}
