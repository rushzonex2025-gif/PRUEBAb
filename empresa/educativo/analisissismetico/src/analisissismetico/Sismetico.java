package analisissismetico;

import java.util.Scanner;

public class Sismetico {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad de datos: ");
        int n = sc.nextInt();

        int[] datos = new int[n];

        System.out.println("Ingrese la secuencia:");

        for (int i = 0; i < n; i++) {
            datos[i] = sc.nextInt();
        }

        boolean dentro = false;

        int inicioRegion = 0;

        int totalRegiones = 0;
        int regionesInestables = 0;

        double mejorPromedio = -999999;
        int posicionMejorPromedio = -1;

        int mejorAlternancia = -1;
        int regionMejorAlterna = -1;

        int totalCeros = 0;
        int totalLongitud = 0;

        for (int i = 0; i < n - 1; i++) {

            // INICIO DE REGIÓN
            if (!dentro &&
                datos[i] > 0 &&
                datos[i + 1] > 0) {

                dentro = true;
                inicioRegion = i;
            }

            // FIN DE REGIÓN
            if (dentro &&
                datos[i] < 0 &&
                datos[i + 1] < 0) {

                int fin = i + 1;

                totalRegiones++;

                int suma = 0;
                int utiles = 0;

                int ceros = 0;

                boolean inestable = false;

                int descenso = 1;

                int alternaActual = 1;
                int mejorLocalAlterna = 1;

                int ultimoUtil = 0;
                boolean primerUtil = true;

                // ANALIZAR REGIÓN
                for (int j = inicioRegion; j <= fin; j++) {

                    totalLongitud++;

                    if (datos[j] == 0) {
                        ceros++;
                        totalCeros++;
                        continue;
                    }

                    suma += datos[j];
                    utiles++;

                    // INESTABILIDAD
                    if (!primerUtil) {

                        if (datos[j] < ultimoUtil) {
                            descenso++;
                        } else {
                            descenso = 1;
                        }

                        if (descenso >= 3) {
                            inestable = true;
                        }

                        // TENDENCIA ALTERNA
                        if ((datos[j] > 0 && ultimoUtil < 0) ||
                            (datos[j] < 0 && ultimoUtil > 0)) {

                            alternaActual++;

                        } else {
                            alternaActual = 1;
                        }

                        if (alternaActual > mejorLocalAlterna) {
                            mejorLocalAlterna = alternaActual;
                        }
                    }

                    ultimoUtil = datos[j];
                    primerUtil = false;
                }

                // PROMEDIO
                if (utiles > 0) {

                    double promedio =
                            (double) suma / utiles;

                    if (promedio > mejorPromedio) {

                        mejorPromedio = promedio;
                        posicionMejorPromedio =
                                inicioRegion;
                    }
                }

                // REGIÓN INESTABLE
                if (inestable) {
                    regionesInestables++;
                }

                // MEJOR ALTERNA
                if (mejorLocalAlterna >
                        mejorAlternancia) {

                    mejorAlternancia =
                            mejorLocalAlterna;

                    regionMejorAlterna =
                            totalRegiones;
                }

                dentro = false;
            }
        }

        double porcentajeEcos = 0;

        if (totalLongitud > 0) {

            porcentajeEcos =
                    (double) totalCeros * 100
                    / totalLongitud;
        }

        System.out.println("\nRESULTADOS");

        System.out.println("Total de regiones: "
                + totalRegiones);

        System.out.println(
                "Posición inicial de la región con mayor promedio: "
                + posicionMejorPromedio);

        System.out.println(
                "Regiones inestables: "
                + regionesInestables);

        System.out.println(
                "Región con mayor tendencia alterna: "
                + regionMejorAlterna);

        System.out.println(
                "Porcentaje de ecos: "
                + porcentajeEcos + "%");

        sc.close();
    }

	}


