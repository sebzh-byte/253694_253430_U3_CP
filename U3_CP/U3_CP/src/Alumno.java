/**
 * Representa a un alumno registrado en Control Escolar.
 */
public class Alumno {
    private final String matricula;
    private String nombre;
    private int cuatrimestre;
    private int prorrogasPendientes;

    public Alumno(String matricula, String nombre, int cuatrimestre, int prorrogasPendientes) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.cuatrimestre = cuatrimestre;
        this.prorrogasPendientes = prorrogasPendientes;
    }

    public String getMatricula() { return matricula; }
    public String getNombre() { return nombre; }
    public int getCuatrimestre() { return cuatrimestre; }
    public int getProrrogasPendientes() { return prorrogasPendientes; }

    // La matrícula no tiene setter: es la clave del árbol y no debe cambiar.
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setCuatrimestre(int cuatrimestre) { this.cuatrimestre = cuatrimestre; }
    public void setProrrogasPendientes(int prorrogasPendientes) { this.prorrogasPendientes = prorrogasPendientes; }

    /** Indica si el alumno tiene prórrogas de pago pendientes de liquidar. */
    public boolean tieneProrrogas() { return prorrogasPendientes > 0; }
}
