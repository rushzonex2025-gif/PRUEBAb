package empresa;

import java.util.Scanner;

public class Empresas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

        Scanner sc = new Scanner(System.in);

        System.out.print("Cantidad total de datos: ");
        int n = sc.nextInt();

        int[] datos = new int[n];

        System.out.println("Ingrese temperaturas (-999 separa días):");

        for (int i = 0; i < n; i++) {
            datos[i] = sc.nextInt();
        }

        int diaActual = 1;
        int diaMasInestable = 1;

        int mayorInestabilidad = -1;
        int descensosMayor = 0;

        boolean existeMismoInicioFin = false;

        int inicioDia = 0;

        for (int i = 0; i <= n; i++) {

            // Fin de día
            if (i == n || datos[i] == -999) {

                int inestabilidad = 0;
                int descensos = 0;

                if (i - inicioDia >= 2) {

                    for (int j = inicioDia; j < i - 1; j++) {

                        int diferencia =
                                Math.abs(datos[j + 1] - datos[j]);

                        inestabilidad += diferencia;

                        if (datos[j + 1] < datos[j]) {
                            descensos++;
                        }
                    }
                }

                // Verificar inicio = fin
                if (i - inicioDia > 0) {

                    if (datos[inicioDia] == datos[i - 1]) {
                        existeMismoInicioFin = true;
                    }
                }

                // Buscar día más inestable
                if (inestabilidad > mayorInestabilidad) {

                    mayorInestabilidad = inestabilidad;
                    diaMasInestable = diaActual;
                    descensosMayor = descensos;
                }

                diaActual++;
                inicioDia = i + 1;
            }
        }

        System.out.println("\nDía más inestable: " + diaMasInestable);
        System.out.println("Nivel de inestabilidad: "
                + mayorInestabilidad);

        System.out.println("Cantidad de descensos: "
                + descensosMayor);

        if (existeMismoInicioFin) {
            System.out.println(
                    "Existe al menos un día donde inicio y fin coinciden.");
        } else {
            System.out.println(
                    "No existe ningún día donde inicio y fin coincidan.");
        }

        sc.close();
    }

	}


