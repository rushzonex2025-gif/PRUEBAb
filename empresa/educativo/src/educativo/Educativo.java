package educativo;

import java.util.Scanner;

public class Educativo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad total de datos: ");
        int n = sc.nextInt();

        int[] datos = new int[n];

        System.out.println("Ingrese las notas (-1 separa secciones):");

        for (int i = 0; i < n; i++) {
            datos[i] = sc.nextInt();
        }

        int inicio = 0;
        int seccion = 1;

        int maxRepeticiones = -1;
        int seccionMax = 1;

        int[] promedios = new int[100];
        int totalSecciones = 0;

        for (int i = 0; i <= n; i++) {

            if (i == n || datos[i] == -1) {

                int suma = 0;
                int cantidad = 0;
                int aprobados = 0;

                int repeticiones = 0;

                boolean descendente = true;

                for (int j = inicio; j < i; j++) {

                    suma += datos[j];
                    cantidad++;

                    if (datos[j] >= 6) {
                        aprobados++;
                    }

                    // Repeticiones consecutivas
                    if (j < i - 1 &&
                        datos[j] == datos[j + 1]) {

                        repeticiones++;
                    }

                    // Orden descendente
                    if (j < i - 1 &&
                        datos[j] < datos[j + 1]) {

                        descendente = false;
                    }
                }

                // Promedio entero
                int promedio = suma / cantidad;
                promedios[totalSecciones] = promedio;
                totalSecciones++;

                // Mayor cantidad de repeticiones
                if (repeticiones > maxRepeticiones) {

                    maxRepeticiones = repeticiones;
                    seccionMax = seccion;
                }

                // Porcentaje aprobación
                double porcentaje =
                        (double) aprobados * 100 / cantidad;

                System.out.println("\nSección " + seccion);
                System.out.println("Promedio entero: "
                        + promedio);

                System.out.println("Porcentaje aprobación: "
                        + porcentaje + "%");

                if (descendente) {
                    System.out.println(
                            "Comportamiento descendente completo.");
                }

                seccion++;

                inicio = i + 1;
            }
        }

        // Buscar coincidencias de promedios enteros
        int coincidencias = 0;

        for (int i = 0; i < totalSecciones; i++) {

            for (int j = i + 1; j < totalSecciones; j++) {

                if (promedios[i] == promedios[j]) {
                    coincidencias++;
                }
            }
        }

        System.out.println("\nSección con más repeticiones consecutivas: "
                + seccionMax);

        System.out.println("Cantidad de coincidencias de promedios: "
                + coincidencias);

        sc.close();
    }

	}


