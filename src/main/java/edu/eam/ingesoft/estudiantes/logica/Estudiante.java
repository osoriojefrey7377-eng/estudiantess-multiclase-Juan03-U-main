package edu.eam.ingesoft.estudiantes.logica;

import java.util.ArrayList;

/**
 * Representa un estudiante con sus asignaturas y datos personales.
 * Permite calcular promedios, determinar estado académico y generar reportes.
 */
public class Estudiante {
    private static final int MAX_ASIGNATURAS = 8;

    private String nombreCompleto;
    private String codigo;
    private int semestre;
    private ArrayList<Asignatura> asignaturas;

    /**
     * Constructor para crear un nuevo estudiante.
     * Si los valores son inválidos, se ajustan automáticamente:
     * - Nombre vacío se reemplaza por "Sin nombre"
     * - Código vacío se reemplaza por "SIN-CODIGO"
     * - Semestre <= 0 se ajusta a 1
     *
     * @param nombreCompleto Nombre completo del estudiante
     * @param codigo         Código único de identificación
     * @param semestre       Semestre que está cursando
     */
    public Estudiante(String nombreCompleto, String codigo, int semestre) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            this.nombreCompleto = "Sin nombre";
        } else {
            this.nombreCompleto = nombreCompleto;
        }

        if (codigo == null || codigo.trim().isEmpty()) {
            this.codigo = "SIN-CODIGO";
        } else {
            this.codigo = codigo;
        }

        if (semestre < 1) {
            this.semestre = 1;
        } else if (semestre > 12) {
            this.semestre = 12;
        } else {
            this.semestre = semestre;
        }
        this.asignaturas = new ArrayList<>();
    }

    /**
     * Obtiene el nombre completo del estudiante.
     *
     * @return Nombre completo
     */
    public String getNombreCompleto() {
        return nombreCompleto;
    }

    /**
     * Obtiene el código del estudiante.
     *
     * @return Código de identificación
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Obtiene el semestre que cursa el estudiante.
     *
     * @return Número de semestre
     */
    public int getSemestre() {
        return semestre;
    }

    /**
     * Obtiene la lista de asignaturas del estudiante.
     *
     * @return ArrayList con todas las asignaturas
     */
    public ArrayList<Asignatura> getAsignaturas() {
        return asignaturas;
    }

    /**
     * Busca una asignatura por su código.
     *
     * @param codigo Código de la asignatura a buscar
     * @return La asignatura encontrada, o null si no existe
     */
    public Asignatura buscarAsignatura(String codigo) {
        if (codigo == null) {
            return null;
        }

        int indice = 0;

        while (indice < asignaturas.size()) {
            Asignatura asignatura = asignaturas.get(indice);

            if (asignatura.getCodigo().equals(codigo)) {

                return asignatura;
            }

            indice++;
        }

        return null;
    }

    /**
     * Agrega una asignatura al estudiante.
     * Crea internamente el objeto Asignatura con el código y nombre proporcionados.
     *
     * @param codigo Código de la asignatura (ej: "MAT101", "PROG201")
     * @param nombre Nombre de la asignatura (ej: "Cálculo I", "Programación")
     * @return true si se agregó exitosamente, false si se alcanzó el límite de 8 asignaturas
     */
    public boolean agregarAsignatura(String codigo, String nombre) {
        if (asignaturas.size() >= MAX_ASIGNATURAS) {
            return false;
        }

        Asignatura nueva = new Asignatura(codigo, nombre);
        asignaturas.add(nueva);

        return true;
    }


    /**
     * Agrega una nota a una asignatura específica del estudiante.
     *
     * @param codigoAsignatura Código de la asignatura a la que se agregará la nota
     * @param nombreNota       Nombre de la evaluación (ej: "Parcial 1")
     * @param valor            Calificación obtenida (0.0 - 5.0)
     * @param porcentaje       Porcentaje que vale en la nota final
     * @return true si se agregó la nota, false si no se encuentra la asignatura o está llena
     */
    public boolean agregarNotaAsignatura(String codigoAsignatura, String nombreNota, double valor, double porcentaje) {
        Asignatura asignatura = buscarAsignatura(codigoAsignatura);

        if (asignatura == null) {
            return false;
        }

        return asignatura.agregarNota(nombreNota, valor, porcentaje);
    }


    /**
     * Calcula la nota final de una asignatura específica.
     *
     * @param codigoAsignatura Código de la asignatura
     * @return La nota final de la asignatura, o -1.0 si no se encuentra o tiene porcentajes inválidos
     */
    public double calcularNotaFinalAsignatura(String codigoAsignatura) {
        Asignatura asignatura = buscarAsignatura(codigoAsignatura);

        if (asignatura == null) {
            return 0.0;
        }
        return asignatura.calcularNotaFinal();
    }


    /**
     * Determina si una asignatura está aprobada.
     *
     * @param codigoAsignatura Código de la asignatura
     * @return true si la asignatura está aprobada (nota >= 3.0), false en caso contrario
     */
    public boolean determinarAprobacion(String codigoAsignatura) {
        Asignatura asignatura = buscarAsignatura(codigoAsignatura);

        if (asignatura == null) {
            return false;
        }

        return asignatura.estaAprobada();
    }


    /**
     * Calcula el promedio general del estudiante.
     * Promedio aritmético de las notas finales de todas las asignaturas.
     * Solo cuenta asignaturas con porcentajes completos (100%).
     *
     * @return El promedio general, o 0.0 si no hay asignaturas o hay errores
     */
    public double calcularPromedioGeneral() {
        if (asignaturas == null || asignaturas.isEmpty()) {
            return 0.0;
        }
        double sumaNotas = 0.0;
        int asignaturaCompleta = 0;

        int i = 0;
        while (i < asignaturas.size()) {
            Asignatura asignatura = asignaturas.get(i);

            double porcentaje = asignatura.calcularPorcentajeAsignado();

            if (Math.abs(porcentaje - 100.0) < 0.01) {
                double notafinal = asignatura.calcularNotaFinal();
                sumaNotas += notafinal;
                asignaturaCompleta++;
            }
            i++;
        }
        if (asignaturaCompleta == 0) {
            return 0.0;
        }

        double promedio = sumaNotas / asignaturaCompleta;
        return Math.round(promedio * 100.0) / 100.0;

    }


    /**
     * Clasifica el rendimiento académico del estudiante según su promedio.
     *
     * @return "Excelente" si promedio >= 4.5,
     * "Bueno" si promedio >= 4.0,
     * "Aceptable" si promedio >= 3.5,
     * "Regular" si promedio >= 3.0,
     * "Deficiente" si promedio < 3.0,
     * "Sin datos" si no hay asignaturas
     */
    public String clasificarRendimiento() {
        double promedioGeneral = calcularPromedioGeneral();
        if (promedioGeneral < 0) {
            return "Sin datos";
        }
        if (promedioGeneral >= 4.5) {
            return "Excelente";
        } else if (promedioGeneral >= 4.0) {
            return "Bueno";
        } else if (promedioGeneral >= 3.5) {
            return "Aceptable";
        } else if (promedioGeneral >= 3.0) {
            return "Regular";
        } else {
            return "Deficiente";
        }
    }


    /**
     * Cuenta cuántas asignaturas aprobó el estudiante.
     * Solo cuenta asignaturas con porcentajes completos (100%).
     *
     * @return Cantidad de asignaturas aprobadas
     */
    public int contarAprobadas() {
        int aprobadas = 0;
        int i = 0;
        while (i < asignaturas.size()) {
            Asignatura asignatura = asignaturas.get(i);
            double porcentaje = asignatura.calcularPorcentajeAsignado();
            if (Math.abs(porcentaje - 100.0) < 0.01) {
                if (asignatura.estaAprobada()) {
                    aprobadas++;
                }
            }
            i++;
        }


        return aprobadas;
    }


    /**
     * Cuenta cuántas asignaturas reprobó el estudiante.
     * Solo cuenta asignaturas con porcentajes completos (100%).
     *
     * @return Cantidad de asignaturas reprobadas
     */
    public int contarReprobadas() {
        int reprobadas = 0;
        int i=0;
        while (i<asignaturas.size()){
            Asignatura asignatura = asignaturas.get(i);
            double porcentaje = asignatura.calcularPorcentajeAsignado();
            if (Math.abs(porcentaje - 100.0)<0.01){
                if (!asignatura.estaAprobada()){
                    reprobadas++;
                }
            }
            i++;
        }
        return reprobadas;
    }


    /**
     * Determina el estado académico del estudiante según materias reprobadas.
     *
     * @return "Regular" si no reprobó ninguna,
     *         "Advertencia" si reprobó entre 1 y la mitad,
     *         "Prueba Académica" si reprobó más de la mitad,
     *         "Sin datos" si no hay asignaturas
     */
    public String determinarEstadoAcademico() {
        int aprobadas = contarAprobadas();
        int reprobadas = contarReprobadas();
        int totalAprobadas = aprobadas + reprobadas;

        if (totalAprobadas==0){
            return "Sin datos";
        }
        if (reprobadas==0){
            return "Regular";
        }
        double porcentajePerdidas = (double) reprobadas / totalAprobadas;
        if (porcentajePerdidas > 0.5){
            return "Prueba Académica";
        }else {

            return "Advertencia";
        }

    }

    /**
     * Encuentra la asignatura con la nota final más alta.
     * Solo considera asignaturas con porcentajes completos (100%).
     *
     * @return La asignatura con mejor nota, o null si no hay asignaturas
     */
    public Asignatura encontrarMejorAsignatura() {

        if (asignaturas == null || asignaturas.isEmpty()){
            return null;
        }
        Asignatura mejorAsignatura = null;
        double mejorNota = -1.0;
        int i=0;
        while (i< asignaturas.size()){
            Asignatura asignatura = asignaturas.get(i);
            double nota = asignatura.calcularNotaFinal();
            if ( nota >= 0 && nota > mejorNota){
                mejorNota = nota;
                mejorAsignatura = asignatura;
            }
            i++;
        }
        return mejorAsignatura;
    }

    /**
     * Encuentra la asignatura con la nota final más baja.
     * Solo considera asignaturas con porcentajes completos (100%).
     *
     * @return La asignatura con peor nota, o null si no hay asignaturas
     */
    public Asignatura encontrarPeorAsignatura() {
        if (asignaturas == null || asignaturas.isEmpty()) {
            return null;
        }

        Asignatura peorAsignatura = null;
        double peorNota = 6.0;

        int i = 0;
        while (i < asignaturas.size()) {
            Asignatura asignatura = asignaturas.get(i);

            if (Math.abs(asignatura.calcularPorcentajeAsignado() - 100.0) < 0.01) {

                double nota = asignatura.calcularNotaFinal();
                if (nota < peorNota) {
                    peorNota = nota;
                    peorAsignatura = asignatura;
                }
            }
            i++;
        }
        return peorAsignatura;
    }


    /**
     * Encuentra la mejor nota individual entre todas las evaluaciones.
     *
     * @return El valor de la mejor nota individual, o 0.0 si no hay notas
     */
    public double encontrarMejorNotaIndividual() {
        if (asignaturas == null || asignaturas.isEmpty()) {
            return 0.0;
        }
        double mejorTotal = -1.0;
        int i = 0;
        while (i < asignaturas.size()) {
            Asignatura asignatura = asignaturas.get(i);
            double mejorLocal = asignatura.getMejorNotaIndividual();

            if (mejorLocal >= 0 && mejorLocal > mejorTotal) {
                mejorTotal = mejorLocal;
            }
            i++;
        }
        return mejorTotal;
    }

    /**
     * Encuentra la peor nota individual entre todas las evaluaciones.
     *
     * @return El valor de la peor nota individual, o 0.0 si no hay notas
     */
    public double encontrarPeorNotaIndividual() {
        if (asignaturas == null || asignaturas.isEmpty()) {
            return -1;
        }

        double peorTotal = 6.0;
        int i = 0;

        while (i < asignaturas.size()) {
            Asignatura a = asignaturas.get(i);
            double peorLocal = a.getPeorNotaIndividual();

            if (peorLocal >= 0 && peorLocal < peorTotal) {
                peorTotal = peorLocal;
            }
            i++;
        }
        return peorTotal;
    }


    /**
     * Genera un reporte completo del estudiante con toda su información académica.
     *
     * @return String formateado con el reporte completo
     */
    public String mostrarReporteCompleto() {
        StringBuilder sb = new StringBuilder();

        sb.append("===== REPORTE ACADÉMICO =====\n");
        sb.append("Estudiante: ").append(nombreCompleto).append("\n");
        sb.append("Código: ").append(codigo).append("\n");
        sb.append("Semestre: ").append(semestre).append("\n");
        sb.append("Asignaturas registradas: ").append(asignaturas.size()).append("\n\n");

        if (asignaturas.isEmpty()) {
            sb.append("⚠ No hay asignaturas registradas.\n");
            return sb.toString();
        }

        sb.append("----- DETALLE DE ASIGNATURAS -----\n");

        int i = 0;
        while (i < asignaturas.size()) {
            Asignatura a = asignaturas.get(i);
            sb.append(a.mostrarDetalle()).append("\n");
            i++;
        }
        sb.append("----- RESUMEN ACADÉMICO -----\n");
        double promedio = calcularPromedioGeneral();
        sb.append("Promedio general: ").append(String.format("%.2f", promedio)).append("\n");
        sb.append("Rendimiento: ").append(clasificarRendimiento()).append("\n");
        sb.append("Estado académico: ").append(determinarEstadoAcademico()).append("\n");
        sb.append("Asignaturas aprobadas: ").append(contarAprobadas()).append("\n");
        sb.append("Asignaturas reprobadas: ").append(contarReprobadas()).append("\n\n");

        sb.append("----- NOTAS EXTREMAS -----\n");
        sb.append("Mejor nota individual: ").append(String.format("%.2f", encontrarMejorNotaIndividual())).append("\n");
        sb.append("Peor nota individual: ").append(String.format("%.2f", encontrarPeorNotaIndividual())).append("\n");

        sb.append("=============================\n");

        return sb.toString();
    }

    /**
     * Obtiene la cantidad actual de asignaturas registradas.
     *
     * @return Número de asignaturas
     */
    public int getCantidadAsignaturas() {
        return asignaturas.size();
    }

    @Override
    public String toString() {
        return String.format("Estudiante: %s (Código: %s, Semestre: %d, Asignaturas: %d)",
                nombreCompleto, codigo, semestre, asignaturas.size());
    }
}