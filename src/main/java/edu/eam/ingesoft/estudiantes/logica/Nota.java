package edu.eam.ingesoft.estudiantes.logica;

/**
 * Representa una nota individual dentro de una asignatura.
 * Cada nota tiene un nombre que identifica el tipo de evaluación,
 * un valor que representa la calificación obtenida (0.0 a 5.0),
 * y un porcentaje que indica cuánto vale en la nota final de la asignatura.
 */
public class Nota {
    private String nombre;
    private double valor;
    private double porcentaje;

    /**
     * Constructor para crear una nueva nota.
     * Si los valores son inválidos, se ajustan automáticamente:
     * - Valor fuera de rango 0.0-5.0 se ajusta al límite más cercano
     * - Porcentaje negativo se ajusta a 0
     * - Nombre vacío se reemplaza por "Sin nombre"
     *
     * @param nombre Nombre descriptivo de la evaluación (ej: "Parcial 1", "Quiz Final")
     * @param valor Calificación obtenida (se ajusta entre 0.0 y 5.0)
     * @param porcentaje Porcentaje que vale esta nota en la nota final (ej: 30 para 30%)
     */
    public Nota(String nombre, double valor, double porcentaje) {
        // TODO: EJERCICIO PARA EL ESTUDIANTE - Implementar validación defensiva
        //
        // 1. Validar y ajustar el nombre:
        //    - Si nombre es null o está vacío (después de trim()), asignar "Sin nombre"
        //    - Si no, asignar el nombre recibido
        //
        // 2. Validar y ajustar el valor (debe estar entre 0.0 y 5.0):
        //    - Si valor < 0.0, asignar 0.0
        //    - Si valor > 5.0, asignar 5.0
        //    - Si no, asignar el valor recibido
        //
        // 3. Validar y ajustar el porcentaje (no debe ser negativo):
        //    - Si porcentaje < 0, asignar 0.0
        //    - Si no, asignar el porcentaje recibido
        //
        // Usa la estructura if-else que viste en los constructores de Estudiante y Asignatura
        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Sin nombre";
        }else {
            this.nombre = nombre;
        }

        //validar valor
        if (valor < 0.0){
            this.valor = 0.0;
        } else if (valor > 5.0) {
            this.valor = 5.0;
        }else {
            this.valor = valor;
        }

        //validar porcentaje

        if (porcentaje < 0){
            this.porcentaje = 0.0;
        } else {
            this.porcentaje= porcentaje;
        }

    }

    /**
     * Obtiene el nombre de la evaluación.
     *
     * @return Nombre de la nota
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene el valor de la calificación.
     *
     * @return Valor de la nota (0.0 a 5.0)
     */
    public double getValor() {
        return valor;
    }

    /**
     * Obtiene el porcentaje que vale esta nota.
     *
     * @return Porcentaje de la nota
     */
    public double getPorcentaje() {
        return porcentaje;
    }

    /**
     * Calcula la contribución de esta nota a la nota final de la asignatura.
     *
     * @return El valor ponderado de la nota (valor × porcentaje/100)
     */
    public double calcularContribucion() {
        return valor * (porcentaje / 100.0);
    }

    /**
     * Verifica si esta nota tiene valores válidos (valor entre 0.0 y 5.0, porcentaje no negativo).
     *
     * @return true si la nota tiene valores válidos
     */
    public boolean esValida() {
        return valor >= 0.0 && valor <= 5.0 && porcentaje >= 0.0;
    }

    @Override
    public String toString() {
        return String.format("%s: %.2f (%.0f%%)", nombre, valor, porcentaje);
    }
}