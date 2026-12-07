import java.util.Locale;
import java.util.Scanner;

public class TercerDepartamental {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        mostrarPortada();

        System.out.println("========================================");
        System.out.println("CONFIGURACIÓN DEL SISTEMA");
        System.out.println("========================================");

        int numAlumnos = leerEnteroPositivo(sc, "Número de alumnos: ");
        int numMaterias = leerEnteroPositivo(sc, "Número de materias: ");

        String[] alumnos = new String[numAlumnos];
        String[] materias = new String[numMaterias];
        double[][] calificaciones = new double[numAlumnos][numMaterias];
        double[] promedios = new double[numAlumnos];

        capturarMaterias(sc, materias);

        System.out.println("Configuración realizada correctamente.");
        System.out.println("========================================");

        boolean alumnosRegistrados = false;
        int opcionSalir = numMaterias + 5;
        int opcion;

        do {
            mostrarMenu(materias);
            opcion = leerEntero(sc, "Selecciona una opción: ");

            if (opcion == 1) {
                capturarAlumnos(sc, alumnos);
                alumnosRegistrados = true;
            } else if (opcion >= 2 && opcion <= numMaterias + 1) {
                if (!alumnosRegistrados) {
                    System.out.println("Primero debes capturar los nombres de los alumnos.");
                } else {
                    int indiceMateria = opcion - 2;
                    capturarCalificaciones(sc, alumnos, materias, calificaciones, indiceMateria);
                }
            } else if (opcion == numMaterias + 2) {
                if (!alumnosRegistrados) {
                    System.out.println("Primero debes capturar los nombres de los alumnos.");
                } else {
                    mostrarCalificaciones(alumnos, materias, calificaciones);
                }
            } else if (opcion == numMaterias + 3) {
                if (!alumnosRegistrados) {
                    System.out.println("Primero debes capturar los nombres de los alumnos.");
                } else {
                    actualizarPromedios(calificaciones, promedios);
                    mostrarPromedios(alumnos, promedios);
                }
            } else if (opcion == numMaterias + 4) {
                if (!alumnosRegistrados) {
                    System.out.println("Primero debes capturar los nombres de los alumnos.");
                } else {
                    actualizarPromedios(calificaciones, promedios);
                    ordenarBurbuja(alumnos, materias, calificaciones, promedios);
                    mostrarOrdenados(alumnos, materias, calificaciones, promedios);
                }
            } else if (opcion == opcionSalir) {
                System.out.println("Saliendo del sistema...");
            } else {
                System.out.println("Opción no válida. Intenta de nuevo.");
            }
        } while (opcion != opcionSalir);

        sc.close();
    }

    public static void mostrarPortada() {
        System.out.println("========================================");
        System.out.println("TERCER EXAMEN DEPARTAMENTAL");
        System.out.println("Alumno: Luis Enrique Anastacio Becerra");
        System.out.println("Boleta: 2026090863");
        System.out.println("Grupo: 3IM10");
        System.out.println("Proyecto: Sistema de control de calificaciones escolares");
        System.out.println("========================================");
    }

    public static int leerEntero(Scanner sc, String mensaje) {
        int valor = 0;
        boolean valido = false;
        while (!valido) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();
            try {
                valor = Integer.parseInt(entrada);
                valido = true;
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Ingresa un número entero.");
            }
        }
        return valor;
    }

    public static int leerEnteroPositivo(Scanner sc, String mensaje) {
        int valor = 0;
        boolean valido = false;
        while (!valido) {
            valor = leerEntero(sc, mensaje);
            if (valor > 0) {
                valido = true;
            } else {
                System.out.println("El valor debe ser mayor que cero.");
            }
        }
        return valor;
    }

    public static double leerCalificacion(Scanner sc, String mensaje) {
        double valor = 0;
        boolean valido = false;
        while (!valido) {
            System.out.print(mensaje);
            String entrada = sc.nextLine().trim();
            try {
                valor = Double.parseDouble(entrada);
                if (valor >= 0 && valor <= 10) {
                    valido = true;
                } else {
                    System.out.println("La calificación debe estar entre 0 y 10.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada no válida. Ingresa una calificación numérica.");
            }
        }
        return valor;
    }

    public static String leerTextoNoVacio(Scanner sc, String mensaje) {
        String texto = "";
        while (texto.isEmpty()) {
            System.out.print(mensaje);
            texto = sc.nextLine().trim();
            if (texto.isEmpty()) {
                System.out.println("Este campo no puede quedar vacío.");
            }
        }
        return texto;
    }

    public static void capturarMaterias(Scanner sc, String[] materias) {
        for (int i = 0; i < materias.length; i++) {
            materias[i] = leerTextoNoVacio(sc, "Nombre de la materia " + (i + 1) + ": ");
        }
    }

    public static void mostrarMenu(String[] materias) {
        System.out.println("\n========================================");
        System.out.println("SISTEMA DE CALIFICACIONES");
        System.out.println("========================================");
        System.out.println("1. Capturar alumnos");
        for (int i = 0; i < materias.length; i++) {
            System.out.println((i + 2) + ". Capturar calificaciones de " + materias[i]);
        }
        int base = materias.length + 2;
        System.out.println(base + ". Mostrar calificaciones");
        System.out.println((base + 1) + ". Mostrar promedios por alumno");
        System.out.println((base + 2) + ". Ordenar alumnos por promedio");
        System.out.println((base + 3) + ". Salir");
        System.out.println("========================================");
    }

    public static void capturarAlumnos(Scanner sc, String[] alumnos) {
        System.out.println("\n========================================");
        System.out.println("CAPTURA DE ALUMNOS");
        System.out.println("========================================");
        for (int i = 0; i < alumnos.length; i++) {
            alumnos[i] = leerTextoNoVacio(sc, "Nombre del alumno " + (i + 1) + ": ");
        }
        System.out.println("Alumnos registrados correctamente.");
    }

    public static void capturarCalificaciones(
            Scanner sc,
            String[] alumnos,
            String[] materias,
            double[][] calificaciones,
            int indiceMateria
    ) {
        System.out.println("\n========================================");
        System.out.println("CAPTURA DE CALIFICACIONES");
        System.out.println(materias[indiceMateria].toUpperCase());
        System.out.println("========================================");
        for (int i = 0; i < alumnos.length; i++) {
            calificaciones[i][indiceMateria] = leerCalificacion(sc, "Calificación de " + alumnos[i] + ": ");
        }
        System.out.println("Calificaciones registradas correctamente.");
    }

    public static String formatearCalificacion(double valor) {
        if (valor == (long) valor) {
            return String.format("%d", (long) valor);
        }
        return String.format(Locale.US, "%.2f", valor);
    }

    public static int calcularAnchoColumna(String encabezado, String[] valores, int minimo) {
        int ancho = Math.max(minimo, encabezado.length() + 3);
        for (int i = 0; i < valores.length; i++) {
            if (valores[i].length() + 3 > ancho) {
                ancho = valores[i].length() + 3;
            }
        }
        return ancho;
    }

    public static void mostrarCalificaciones(String[] alumnos, String[] materias, double[][] calificaciones) {
        int anchoAlumno = calcularAnchoColumna("Alumno", alumnos, 18);
        int[] anchosMaterias = new int[materias.length];
        for (int j = 0; j < materias.length; j++) {
            anchosMaterias[j] = Math.max(16, materias[j].length() + 3);
        }

        System.out.println("\n========================================");
        System.out.println("CALIFICACIONES");
        System.out.println("========================================");
        System.out.printf("%-" + anchoAlumno + "s", "Alumno");
        for (int j = 0; j < materias.length; j++) {
            System.out.printf("%-" + anchosMaterias[j] + "s", materias[j]);
        }
        System.out.println();

        for (int i = 0; i < alumnos.length; i++) {
            System.out.printf("%-" + anchoAlumno + "s", alumnos[i]);
            for (int j = 0; j < materias.length; j++) {
                System.out.printf("%-" + anchosMaterias[j] + "s", formatearCalificacion(calificaciones[i][j]));
            }
            System.out.println();
        }
        System.out.println("========================================");
    }

    public static double calcularPromedioAlumno(double[] calificacionesAlumno) {
        double suma = 0;
        for (int j = 0; j < calificacionesAlumno.length; j++) {
            suma += calificacionesAlumno[j];
        }
        return suma / calificacionesAlumno.length;
    }

    public static void actualizarPromedios(double[][] calificaciones, double[] promedios) {
        for (int i = 0; i < calificaciones.length; i++) {
            promedios[i] = calcularPromedioAlumno(calificaciones[i]);
        }
    }

    public static void mostrarPromedios(String[] alumnos, double[] promedios) {
        int anchoAlumno = calcularAnchoColumna("Alumno", alumnos, 18);

        System.out.println("\n========================================");
        System.out.println("PROMEDIOS POR ALUMNO");
        System.out.println("========================================");
        System.out.printf("%-" + anchoAlumno + "s%-12s%n", "Alumno", "Promedio");
        for (int i = 0; i < alumnos.length; i++) {
            System.out.printf(Locale.US, "%-" + anchoAlumno + "s%-12.2f%n", alumnos[i], promedios[i]);
        }
        System.out.println("========================================");
    }

    public static void ordenarBurbuja(
            String[] alumnos,
            String[] materias,
            double[][] calificaciones,
            double[] promedios
    ) {
        int n = alumnos.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (promedios[j] < promedios[j + 1]) {
                    double tempProm = promedios[j];
                    promedios[j] = promedios[j + 1];
                    promedios[j + 1] = tempProm;

                    String tempAlumno = alumnos[j];
                    alumnos[j] = alumnos[j + 1];
                    alumnos[j + 1] = tempAlumno;

                    for (int k = 0; k < materias.length; k++) {
                        double tempCal = calificaciones[j][k];
                        calificaciones[j][k] = calificaciones[j + 1][k];
                        calificaciones[j + 1][k] = tempCal;
                    }
                }
            }
        }
    }

    public static void mostrarOrdenados(
            String[] alumnos,
            String[] materias,
            double[][] calificaciones,
            double[] promedios
    ) {
        int anchoAlumno = calcularAnchoColumna("Alumno", alumnos, 18);
        int[] anchosMaterias = new int[materias.length];
        for (int j = 0; j < materias.length; j++) {
            anchosMaterias[j] = Math.max(16, materias[j].length() + 3);
        }

        System.out.println("\n========================================");
        System.out.println("ALUMNOS ORDENADOS POR PROMEDIO");
        System.out.println("========================================");
        System.out.printf("%-" + anchoAlumno + "s", "Alumno");
        for (int j = 0; j < materias.length; j++) {
            System.out.printf("%-" + anchosMaterias[j] + "s", materias[j]);
        }
        System.out.printf("%-12s%n", "Promedio");

        for (int i = 0; i < alumnos.length; i++) {
            System.out.printf("%-" + anchoAlumno + "s", alumnos[i]);
            for (int j = 0; j < materias.length; j++) {
                System.out.printf("%-" + anchosMaterias[j] + "s", formatearCalificacion(calificaciones[i][j]));
            }
            System.out.printf(Locale.US, "%-12.2f%n", promedios[i]);
        }
        System.out.println("========================================");
    }
}