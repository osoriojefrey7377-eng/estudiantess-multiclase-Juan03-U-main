package edu.eam.ingesoft.estudiantes.logica;

import java.util.ArrayList;

/**
 * Representa una asignatura cursada por un estudiante.
 * Cada asignatura tiene un código identificador, nombre y una colección de notas.
 * Permite calcular la nota final mediante promedio ponderado
 * y determinar el estado de aprobación.
 */
public class Asignatura {
    private static final int MAX_NOTAS = 10;
    private static final double NOTA_APROBACION = 3.0;
    private static final double NOTA_EXCELENCIA = 4.5;

    private String codigo;
    private String nombre;
    private ArrayList<Nota> notas;

    /**
     * Constructor para crear una nueva asignatura.
     * Si el código o nombre son inválidos, se usan valores por defecto.
     *
     * @param codigo Código identificador de la asignatura (ej: "MAT101", "PROG201")
     * @param nombre Nombre de la asignatura (ej: "Cálculo", "Programación")
     */
    public Asignatura(String codigo, String nombre) {
        if (codigo == null || codigo.trim().isEmpty()) {
            this.codigo = "SIN-CODIGO";
        } else {
            this.codigo = codigo;
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            this.nombre = "Sin nombre";
        } else {
            this.nombre = nombre;
        }
        this.notas = new ArrayList<>();
    }

    /**
     * Obtiene el código de la asignatura.
     *
     * @return Código de la asignatura
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Obtiene el nombre de la asignatura.
     *
     * @return Nombre de la asignatura
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Obtiene la lista de notas de la asignatura.
     *
     * @return ArrayList con todas las notas
     */
    public ArrayList<Nota> getNotas() {
        return notas;
    }

    /**
     * Calcula el porcentaje total asignado hasta el momento.
     * Suma los porcentajes de todas las notas registradas.
     *
     * @return La suma de todos los porcentajes (0.0 si no hay notas)
     */
    public double calcularPorcentajeAsignado() {
        double acumulado = 0.0;
        int i =0;
        while ( i < notas.size()){
            acumulado+= notas.get(i).getPorcentaje();
            i++;
        }
        return acumulado;
    }


    /**
     * Agrega una nota a la asignatura.
     * Crea internamente el objeto Nota con los parámetros proporcionados.
     * Valida que al agregar esta nota no se supere el 100% de porcentajes.
     *
     * @param nombre Nombre de la evaluación (ej: "Parcial 1", "Quiz Final")
     * @param valor Calificación obtenida (0.0 - 5.0, se ajusta automáticamente)
     * @param porcentaje Porcentaje que vale en la nota final (ej: 30 para 30%)
     * @return true si se agregó exitosamente, false si se alcanzó el límite de 10 notas
     *         o si agregar esta nota superaría el 100% de porcentajes
     */
    public boolean agregarNota(String nombre, double valor, double porcentaje) {
        if (notas.size() >= MAX_NOTAS){
            return false;
        }
        double porcentajeAct= calcularPorcentajeAsignado();
        if (porcentajeAct + porcentaje > 100.0) {
            return false;}
        Nota notaNueva = new Nota(nombre, valor, porcentaje);
        notas.add(notaNueva);
        return true;

    }

    /**
     * Calcula la nota final de la asignatura usando promedio ponderado.
     * Calcula con el porcentaje asignado hasta el momento, no requiere que sumen 100%.
     * Fórmula: Σ(valor × porcentaje/100)
     *
     * @return La nota final calculada con los porcentajes disponibles,
     *         o 0.0 si no hay notas
     */
    public double calcularNotaFinal() {
        if (notas == null || notas.isEmpty()){
            return 0.0;
        }
        double acumulado = 0.0;
        int i = 0;
        while (i < notas.size()){
            Nota nota = notas.get(i);
            double contribucion = nota.calcularContribucion();
            acumulado += contribucion;
            i++;
        }
        double resultado = Math.round(acumulado*100.0)/100.0;
        return resultado;

    }

    /**
     * Determina el estado de aprobación de la asignatura.
     *
     * @return "Aprobada con Excelencia" si nota >= 4.5,
     *         "Aprobada" si nota >= 3.0,
     *         "Reprobada" si nota < 3.0,
     *         "Sin datos" si no hay notas
     */
    public String determinarEstado() {
        if (notas.isEmpty() || Math.abs(calcularPorcentajeAsignado()-100.0)>0.01){
            return "Sin datos";
        }
        double notaFinal = calcularNotaFinal();

        if (notaFinal >= NOTA_EXCELENCIA){
            return "Aprobada con Excelencia";
        } else if (notaFinal >= NOTA_APROBACION) {
            return "Aprobada";
        } else {
            return "Reprobada";
        }

    }

    /**
     * Verifica si la asignatura está aprobada (nota final >= 3.0).
     *
     * @return true si está aprobada, false en caso contrario
     */
    public boolean estaAprobada() {
        double resultado = calcularNotaFinal();
        if (resultado >= 3.0){
            return true;
        } else {
            return false;
        }
    }


    /**
     * Obtiene la cantidad actual de notas registradas.
     *
     * @return Número de notas en la asignatura
     */
    public int getCantidadNotas() {
        return notas.size();
    }

    /**
     * Obtiene la mejor nota individual de la asignatura.
     *
     * @return El valor de la mejor nota, o 0.0 si no hay notas
     */
    public double getMejorNotaIndividual() {
        if (notas == null|| notas.isEmpty()){
            return 0.0;
        }
        double mejor = -1.0;
        int i = 0;
        while (i < notas.size()){
            Nota nota = notas.get(i);
            double valor = nota.getValor();
            if (valor>mejor){
                mejor = valor;
            }
            i++;
        }
        return mejor;
    }


    /**
     * Obtiene la peor nota individual de la asignatura.
     *
     * @return El valor de la peor nota, o 0.0 si no hay notas
     */
    public double getPeorNotaIndividual() {
        if (notas == null|| notas.isEmpty()){
            return 0.0;
        }
        double peor = 6.0;
        int i = 0;
        while (i < notas.size()){
            Nota nota = notas.get(i);
            double valor = nota.getValor();
            if (valor>= 0 && valor < peor){
                peor = valor;
            }
            i++;
        }
        return peor;
    }

    /**
     * Genera un reporte detallado de la asignatura con todas sus notas.
     *
     * @return String formateado con el detalle de la asignatura
     */
    public String mostrarDetalle() {
        StringBuilder sb = new StringBuilder();
        sb.append("Asignatura: ").append(nombre).append(" (").append(codigo).append(")\n");
        sb.append("Notas:\n");

        int j = 0;
        while (j < notas.size()) {
            Nota n = notas.get(j);
            sb.append(" - ").append(n.getNombre())
                    .append(": ").append(n.getValor())
                    .append(" (").append(n.getPorcentaje()).append("%)\n");
            j++;
        }

        sb.append("Nota Final: ").append(String.format("%.2f", calcularNotaFinal())).append("\n");
        sb.append("Estado: ").append(determinarEstado()).append("\n");
        return sb.toString();

    }


    @Override
    public String toString() {
        if (notas.isEmpty()) {
            return String.format("[%s] %s: Sin notas", codigo, nombre);
        }
        double notaFinal = calcularNotaFinal();
        return String.format("[%s] %s: %.2f (%s)", codigo, nombre, notaFinal, determinarEstado());
    }
}