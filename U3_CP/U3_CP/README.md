# Caso práctico #6 — Control Escolar con Árbol Binario de Búsqueda

Programa en Java que simula la consulta de alumnos durante el periodo de inscripciones,
identificando a quienes tienen prórrogas de pago pendientes de liquidar.

## Estructura de datos
Árbol Binario de Búsqueda implementado de forma artesanal (clases `Nodo` y `ArbolAlumnos`),
ordenado por **matrícula**. El recorrido **inorden** devuelve los alumnos ya ordenados.

## Funcionalidades
1. Agregar estudiante (matrícula, nombre, cuatrimestre, prórrogas pendientes).
2. Ver la lista completa de alumnos (matrícula y nombre).
3. Ver alumnos con prórrogas pendientes (matrícula, nombre y cantidad).
4. Buscar alumno por matrícula.
5. Editar información de un alumno (nombre, cuatrimestre o prórrogas pendientes).
6. Cargar datos de prueba.

## Archivos
| Archivo | Descripción |
|---|---|
| `src/Alumno.java` | Datos del alumno |
| `src/Nodo.java` | Nodo del árbol (dato + hijo izquierdo/derecho) |
| `src/ArbolAlumnos.java` | Inserción, búsqueda y recorridos inorden |
| `src/Main.java` | Menú de consola |

## Cómo ejecutar
```bash
cd src
javac -encoding UTF-8 *.java
java Main
```
Requiere Java 14 o superior.
